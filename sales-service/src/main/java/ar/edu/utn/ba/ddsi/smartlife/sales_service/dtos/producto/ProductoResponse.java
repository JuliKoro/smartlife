package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

/**
 * DTO de <b>salida</b> con los datos de un producto.
 *
 * Nunca se devuelve la entidad {@code Producto} al exterior: se elige qué datos exponer.
 * En vez del objeto TipoProducto completo (con sus impuestos) se devuelve solo su id y su
 * descripción. Lo arma el service con su método de mapeo {@code toResponse}.
 */
public record ProductoResponse(
	Long id,
	Long comercioId,
	Long tipoProductoId,
	String tipoProductoDescripcion,
	double precioBase,
	String descripcion
) {
}
