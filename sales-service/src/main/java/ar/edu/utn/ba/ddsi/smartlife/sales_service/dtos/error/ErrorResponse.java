package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.error;

import java.time.Instant;

/**
 * DTO de <b>salida</b> para todos los errores. Lo arma el GlobalExceptionHandler.
 *
 * Tener el mismo formato en todas las respuestas de error facilita a quien consume la API.
 * Ejemplo: {"error": "not_found", "message": "No se encontró producto con id 3", "timestamp": "..."}
 */
public record ErrorResponse(
	String error,      // código corto del tipo de error (not_found, bad_request, ...)
	String message,    // mensaje legible, viene de la excepción
	Instant timestamp  // momento en que ocurrió
) {
}
