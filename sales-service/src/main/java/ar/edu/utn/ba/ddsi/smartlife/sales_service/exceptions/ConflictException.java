package ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions;

/**
 * Pensada para conflictos con el estado actual de un recurso (por ejemplo, un duplicado).
 * El GlobalExceptionHandler la traduce a <b>409 Conflict</b>. Todavía no se usa.
 * No chequeada (RuntimeException).
 */
public class ConflictException extends RuntimeException {
	public ConflictException(String message) {
		super(message);
	}
}
