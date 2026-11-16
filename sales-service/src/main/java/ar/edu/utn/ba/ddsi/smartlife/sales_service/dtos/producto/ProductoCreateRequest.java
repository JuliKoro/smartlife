package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto;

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
 *   <li>En Java todo es nulleable por defecto, por eso el service valida los campos.</li>
 * </ul>
 */
public record ProductoCreateRequest(
	Long comercioId,
	Long tipoProductoId,
	double precioBase,
	String descripcion
) {
}
