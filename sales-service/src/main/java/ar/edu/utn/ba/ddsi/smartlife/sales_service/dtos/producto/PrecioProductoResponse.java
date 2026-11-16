package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

/**
 * DTO de <b>salida</b> del CU "Consultar precio de productos"
 * (GET /sales-service/productos/{id}/precio).
 *
 * DTO específico: devuelve solo lo que tiene que ver con el precio.
 * {@code precioFinal = precioBase + impuestos}.
 * Ejemplo con "Smart TV 50" (Electrónico, base 100): impuestos 87 (IVA 21 + EO 66), final 187.
 */
public record PrecioProductoResponse(
	Long productoId,
	double precioBase,
	double impuestos,
	double precioFinal
) {
}
