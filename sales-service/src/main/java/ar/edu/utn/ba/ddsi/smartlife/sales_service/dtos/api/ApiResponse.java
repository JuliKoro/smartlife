package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.api;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.error.ErrorResponse;

import java.time.Instant;

/**
 * Formato de respuesta <b>estándar</b> para todos los endpoints.
 *
 * Pregunta de clase: "¿estaría bien tener un modelo de respuesta fijo para todos los
 * endpoints?". El docente respondió que sí: que todas las respuestas tengan algo estándar,
 * por ejemplo un {@code success} true/false y un campo {@code data} con lo concreto que se
 * devuelve. Así quien consume la API (el Frontend Server) siempre lee la misma estructura.
 *
 * <pre>
 * Éxito: { "success": true,  "data": {...},  "error": null,                          "timestamp": "..." }
 * Error: { "success": false, "data": null,   "error": {"code": "...", "message": "..."}, "timestamp": "..." }
 * </pre>
 *
 * Es un record <b>genérico</b>: {@code T} es el tipo del DTO que va en {@code data}
 * (un ProductoResponse, una List de ProductoResponse, un VentaResponse, ...).
 * Los métodos estáticos {@code ok} y {@code error} son <i>factory methods</i> que evitan
 * repetir {@code true/false}, {@code null} e {@code Instant.now()} en cada controller.
 */
public record ApiResponse<T>(
	boolean success,
	T data,
	ErrorResponse error,
	Instant timestamp
) {

	public static <T> ApiResponse<T> ok(T data) {
		return new ApiResponse<>(true, data, null, Instant.now());
	}

	public static <T> ApiResponse<T> error(ErrorResponse error) {
		return new ApiResponse<>(false, null, error, Instant.now());
	}
}
