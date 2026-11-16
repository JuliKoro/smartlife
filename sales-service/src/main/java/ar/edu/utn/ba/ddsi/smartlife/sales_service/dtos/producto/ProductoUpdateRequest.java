package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * DTO de <b>entrada</b> para modificar un producto (body del PUT /sales-service/productos/{id}).
 *
 * Es distinto de {@link ProductoCreateRequest} porque crear y actualizar no siempre piden
 * los mismos datos.
 * No trae el {@code id}: siguiendo la observación del docente y la convención REST, el id
 * del recurso a modificar va en la ruta ({@code PUT /sales-service/productos/{id}}).
 * Las validaciones son declarativas (ver {@link ProductoCreateRequest}).
 */
public record ProductoUpdateRequest(
	@NotNull(message = "es obligatorio")
	Long comercioId,

	@NotNull(message = "es obligatorio")
	Long tipoProductoId,

	@Positive(message = "debe ser mayor a cero")
	double precioBase,

	@NotBlank(message = "es obligatoria")
	String descripcion
) {
}
