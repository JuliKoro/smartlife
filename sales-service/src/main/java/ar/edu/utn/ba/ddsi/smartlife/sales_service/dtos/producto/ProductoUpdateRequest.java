package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

/**
 * DTO de <b>entrada</b> para modificar un producto (body del PUT /sales-service/productos).
 *
 * Es distinto de {@link ProductoCreateRequest} porque crear y actualizar no siempre piden
 * los mismos datos.
 * No trae el {@code id}: siguiendo la observación del docente y la convención REST, el id
 * del recurso a modificar va en la ruta ({@code PUT /sales-service/productos/{id}}).
 */
public record ProductoUpdateRequest(
	Long comercioId,
	Long tipoProductoId,
	double precioBase,
	String descripcion
) {
}
