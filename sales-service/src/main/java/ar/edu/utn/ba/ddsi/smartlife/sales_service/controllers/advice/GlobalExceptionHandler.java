package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers.advice;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.error.ErrorResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.BusinessException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ConflictException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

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
 * Pendiente: el caso práctico pide manejar los errores con el <b>Logging SDK</b>
 * (componente transversal). Este es el lugar natural para enchufarlo, porque todas
 * las excepciones pasan por acá.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	// Recurso inexistente (producto, comercio o tipo de producto) → 404 Not Found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
		return build(HttpStatus.NOT_FOUND, "not_found", ex.getMessage());
	}

	// Validaciones o reglas de negocio que no se cumplen → 400 Bad Request.
	// IllegalArgumentException es la que lanza el dominio (por ejemplo, ItemVenta con cantidad <= 0).
	@ExceptionHandler({BusinessException.class, IllegalArgumentException.class})
	public ResponseEntity<ErrorResponse> handleBadRequest(RuntimeException ex) {
		return build(HttpStatus.BAD_REQUEST, "bad_request", ex.getMessage());
	}

	// Conflicto con el estado actual del recurso → 409 Conflict (definida, todavía sin uso)
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ErrorResponse> handleConflict(ConflictException ex) {
		return build(HttpStatus.CONFLICT, "conflict", ex.getMessage());
	}

	// Red de seguridad: cualquier otra excepción → 500, sin exponer detalles internos al cliente
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex) {
		return build(HttpStatus.INTERNAL_SERVER_ERROR, "internal_error", "Ocurrió un error interno");
	}

	// Arma la respuesta de error personalizada: código HTTP + DTO ErrorResponse en el body.
	// ResponseEntity es otra forma (además de @ResponseStatus) de elegir el código de estado.
	private ResponseEntity<ErrorResponse> build(HttpStatus status, String error, String message) {
		return ResponseEntity.status(status)
			.body(new ErrorResponse(error, message, Instant.now()));
	}
}
