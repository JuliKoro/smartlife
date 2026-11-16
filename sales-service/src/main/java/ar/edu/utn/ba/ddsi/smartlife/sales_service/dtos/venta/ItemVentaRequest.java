package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta;

/**
 * DTO de <b>entrada</b> para cada item de una venta: qué producto (por ID) y cuántas unidades.
 */
public record ItemVentaRequest(
	Long productoId,
	int cantidad
) {
}
