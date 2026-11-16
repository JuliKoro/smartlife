package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

/**
 * DTO de <b>entrada</b> para modificar un producto (body del PUT /sales-service/productos).
 *
 * Es distinto de {@link ProductoCreateRequest} porque crear y actualizar no siempre piden
 * los mismos datos. Acá sí viene el {@code id} del producto a modificar.
 * Nota del docente: por convención REST el id debería ir en la ruta ({@code /productos/{id}})
 * y no en el body; se mantiene así porque es lo que propone la API sugerida del enunciado.
 */
public record ProductoUpdateRequest(
	Long id,
	Long comercioId,
	Long tipoProductoId,
	double precioBase,
	String descripcion
) {
}
