package ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions;

/**
 * Se lanza cuando no se encuentra un recurso por su ID (producto, comercio, tipo de producto).
 * El GlobalExceptionHandler la traduce a <b>404 Not Found</b>.
 *
 * Hereda de {@link RuntimeException}: es una excepción <b>no chequeada</b>, no obliga a usar
 * try/catch ni a declararla con {@code throws}. Por eso en los services no aparecen try/catch.
 */
public class ResourceNotFoundException extends RuntimeException {
	public ResourceNotFoundException(String message) {
		super(message);
	}
}
