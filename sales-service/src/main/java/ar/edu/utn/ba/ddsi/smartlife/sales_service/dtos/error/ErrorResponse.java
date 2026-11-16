package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.error;

/**
 * Detalle de un error. Viaja en el campo {@code error} de la respuesta estándar
 * ({@link ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.api.ApiResponse}).
 * Lo arma el GlobalExceptionHandler.
 *
 * Ejemplo: {"code": "not_found", "message": "No se encontró producto con id 3"}
 */
public record ErrorResponse(
	String code,     // código corto del tipo de error (not_found, bad_request, validation_error, ...)
	String message   // mensaje legible, viene de la excepción
) {
}
