package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * DTO de <b>entrada</b> para dar de alta un producto (body del POST /sales-service/productos).
 *
 * <ul>
 *   <li>No tiene {@code id}: el ID lo genera el sistema, no viene de afuera.</li>
 *   <li>Llegan IDs ({@code comercioId}, {@code tipoProductoId}), no objetos: el service
 *       va a buscar esos objetos al repositorio.</li>
 *   <li>Es un {@code record}: clase inmutable (value object). Java genera el constructor,
 *       los getters con el nombre del campo ({@code request.comercioId()}), equals,
 *       hashCode y toString. Disponible desde Java 16.</li>
 * </ul>
 *
 * <b>Validaciones declarativas (Bean Validation):</b> en Java todo es nulleable por defecto,
 * así que hay que validar. En vez de hacerlo "a mano" con ifs en el service, se declaran las
 * reglas con anotaciones sobre cada campo. Se ejecutan cuando el controller recibe el DTO con
 * {@code @Valid}; si alguna falla, Spring lanza {@code MethodArgumentNotValidException} y el
 * GlobalExceptionHandler responde 400 con el detalle de cada campo inválido.
 */
public record ProductoCreateRequest(
	@NotNull(message = "es obligatorio")
	Long comercioId,

	@NotNull(message = "es obligatorio")
	Long tipoProductoId,

	@Positive(message = "debe ser mayor a cero") // si no viene en el JSON queda en 0 y también falla
	double precioBase,

	@NotBlank(message = "es obligatoria") // no null, no "" y no solo espacios
	String descripcion
) {
}
