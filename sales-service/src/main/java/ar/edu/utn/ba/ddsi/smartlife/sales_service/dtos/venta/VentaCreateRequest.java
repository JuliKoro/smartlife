package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * DTO de <b>entrada</b> para registrar una venta (body del POST /sales-service/ventas).
 *
 * Una venta pertenece a un comercio y tiene uno o varios items.
 * Los records pueden contener otros DTOs: acá una lista de {@link ItemVentaRequest}.
 *
 * Validaciones declarativas: {@code @NotEmpty} exige al menos un item, y el {@code @Valid}
 * dentro del genérico ({@code List<@Valid ItemVentaRequest>}) hace que también se validen
 * las anotaciones de cada item (validación en cascada).
 */
public record VentaCreateRequest(
	@NotNull(message = "es obligatorio")
	Long comercioId,

	@NotEmpty(message = "la venta debe incluir al menos un item")
	List<@Valid ItemVentaRequest> items
) {
}
