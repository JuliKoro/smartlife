package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers.advice;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.api.ApiResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.error.ErrorResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.BusinessException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ConflictException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.common.logging.Logger;
import org.springframework.http.HttpStatus;
import jakarta.servlet.ServletException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

/**
 * Manejador global de excepciones.
 *
 * Pregunta de clase: si en ningún service ni controller hay try/catch, ¿quién atrapa
 * las excepciones? Esta clase. Si una excepción no se atrapa en ningún lado, el
 * servidor responde 500, y lo correcto es devolver un 404, 400, 409, etc.
 *
 * <ul>
 *   <li>{@code @RestControllerAdvice}: le indica a Spring que esta clase maneja las
 *       excepciones de todos los controllers. No hay que registrarla en ningún lado:
 *       con la anotación alcanza ("magia de Spring Boot").</li>
 *   <li>{@code @ExceptionHandler(X.class)}: toda excepción de tipo X que se propague
 *       hasta el controller entra a ese método.</li>
 * </ul>
 *
 * <b>Logging SDK:</b> el caso práctico pide manejar los errores con el Logging SDK
 * (componente transversal de common-lib). Como todas las excepciones pasan por acá, este es
 * el lugar donde se registran. Solo se registran los errores <b>inesperados</b> (500): un 404
 * o un 400 son respuestas esperables del negocio, no fallas del sistema.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	// Logger del Logging SDK (interfaz de common-lib). Spring lo inyecta desde LoggingSdkConfig.
	private final Logger registroDeErrores;

	public GlobalExceptionHandler(Logger registroDeErrores) {
		this.registroDeErrores = registroDeErrores;
	}

	// Recurso inexistente (producto, comercio o tipo de producto) → 404 Not Found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleNotFound(ResourceNotFoundException ex) {
		return build(HttpStatus.NOT_FOUND, "not_found", ex.getMessage());
	}

	// Validaciones o reglas de negocio que no se cumplen → 400 Bad Request.
	// IllegalArgumentException es la que lanza el dominio (por ejemplo, ItemVenta con cantidad <= 0).
	@ExceptionHandler({BusinessException.class, IllegalArgumentException.class})
	public ResponseEntity<ApiResponse<Void>> handleBadRequest(RuntimeException ex) {
		return build(HttpStatus.BAD_REQUEST, "bad_request", ex.getMessage());
	}

	// Falló alguna validación declarativa del DTO (@NotNull, @Positive, ...) al usar @Valid → 400.
	// Se arma un mensaje con cada campo inválido, por ejemplo: "precioBase: debe ser mayor a cero".
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
		String detalle = ex.getBindingResult().getFieldErrors().stream()
			.map(error -> error.getField() + ": " + error.getDefaultMessage())
			.sorted()
			.collect(Collectors.joining("; "));
		return build(HttpStatus.BAD_REQUEST, "validation_error", detalle);
	}

	// El body no vino o no es un JSON válido para el DTO → 400
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse<Void>> handleBodyIlegible(HttpMessageNotReadableException ex) {
		return build(HttpStatus.BAD_REQUEST, "bad_request", "El body es obligatorio y debe ser un JSON válido");
	}

	// Un parámetro de la ruta o del query no tiene el tipo esperado (ej.: /productos/abc) → 400
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiResponse<Void>> handleTipoInvalido(MethodArgumentTypeMismatchException ex) {
		return build(HttpStatus.BAD_REQUEST, "bad_request", "Valor inválido para el parámetro '" + ex.getName() + "'");
	}

	// Excepciones propias de Spring MVC que ya traen su código HTTP: ruta inexistente (404),
	// verbo no soportado (405), parámetro obligatorio faltante (400), etc. Todas implementan la
	// interfaz org.springframework.web.ErrorResponse (nombre completo porque se llama igual que
	// nuestro DTO). Sin este handler caerían en el de Exception y saldrían como 500.
	@ExceptionHandler({ServletException.class, ErrorResponseException.class})
	public ResponseEntity<ApiResponse<Void>> handleErrorDeSpring(Exception ex) {
		if (ex instanceof org.springframework.web.ErrorResponse errorDeSpring) {
			HttpStatus status = HttpStatus.valueOf(errorDeSpring.getStatusCode().value());
			return build(status, status.name().toLowerCase(), errorDeSpring.getBody().getDetail());
		}
		return handleUnexpected(ex);
	}

	// Conflicto con el estado actual del recurso → 409 Conflict (definida, todavía sin uso)
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ApiResponse<Void>> handleConflict(ConflictException ex) {
		return build(HttpStatus.CONFLICT, "conflict", ex.getMessage());
	}

	// Red de seguridad: cualquier otra excepción → 500, sin exponer detalles internos al cliente
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception ex) {
		// Error no contemplado: se registra con el Logging SDK (fecha, tipo, mensaje, stack trace)
		registroDeErrores.log(ex);
		return build(HttpStatus.INTERNAL_SERVER_ERROR, "internal_error", "Ocurrió un error interno");
	}

	// Arma la respuesta de error: código HTTP + respuesta estándar con success = false.
	// ResponseEntity es otra forma (además de @ResponseStatus) de elegir el código de estado.
	private ResponseEntity<ApiResponse<Void>> build(HttpStatus status, String code, String message) {
		// Deja registrado en el log qué respuesta de error salió (WARN para 4xx, ERROR para 5xx)
		if (status.is5xxServerError()) {
			log.error("Respuesta {} {}: {}", status.value(), code, message);
		} else {
			log.warn("Respuesta {} {}: {}", status.value(), code, message);
		}
		return ResponseEntity.status(status)
			.body(ApiResponse.error(new ErrorResponse(code, message)));
	}
}
