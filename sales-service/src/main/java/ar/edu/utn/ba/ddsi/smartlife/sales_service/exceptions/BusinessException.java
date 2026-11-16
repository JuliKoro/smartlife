package ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions;

/**
 * Se lanza cuando falla una validación o una regla de negocio (campo obligatorio vacío,
 * precio menor o igual a cero, producto que no pertenece al comercio, ...).
 * El GlobalExceptionHandler la traduce a <b>400 Bad Request</b>. No chequeada (RuntimeException).
 */
public class BusinessException extends RuntimeException {
	public BusinessException(String message) {
		super(message);
	}
}
