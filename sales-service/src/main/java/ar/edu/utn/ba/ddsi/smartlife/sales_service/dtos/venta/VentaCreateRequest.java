package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta;

import java.util.List;

/**
 * DTO de <b>entrada</b> para registrar una venta (body del POST /sales-service/ventas).
 *
 * Una venta pertenece a un comercio y tiene uno o varios items.
 * Los records pueden contener otros DTOs: acá una lista de {@link ItemVentaRequest}.
 */
public record VentaCreateRequest(
	Long comercioId,
	List<ItemVentaRequest> items
) {
}
