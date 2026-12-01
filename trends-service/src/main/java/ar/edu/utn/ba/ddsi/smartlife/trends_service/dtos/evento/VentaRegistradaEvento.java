package ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.evento;

/**
 * Evento de dominio {@code VentaRegistrada}, emitido por sales-service al confirmarse una venta.
 * <p>
 * Lleva solo lo mínimo que necesita este servicio: el ID del producto (el ID compartido entre microservicios) y
 * la cantidad vendida. No se duplican otros datos de ventas. Es un {@code record}: inmutable, con constructor,
 * accesores ({@code productoId()}) y equals/hashCode generados.
 * </p>
 */
public record VentaRegistradaEvento(
	long productoId,
	int cantidadVendida
) {
}
