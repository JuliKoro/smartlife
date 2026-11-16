package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * DTO de <b>entrada</b> para cada item de una venta: qué producto (por ID) y cuántas unidades.
 * Se valida en cascada desde {@link VentaCreateRequest}.
 */
public record ItemVentaRequest(
	@NotNull(message = "es obligatorio")
	Long productoId,

	@Positive(message = "debe ser mayor a cero")
	int cantidad
) {
}
