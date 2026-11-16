package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta;

import java.time.LocalDate;
import java.util.List;

/**
 * <b>Detalle completo</b> de una venta: cabecera, cada item con sus impuestos y los totales.
 *
 * Es el JSON que se envía hacia afuera del servicio cuando ocurre una venta: a SVIBAA (que
 * verifica que los impuestos estén bien aplicados) y como cuerpo del evento VentaRegistrada,
 * que según el enunciado debe llevar "el detalle completo de la venta en formato JSON".
 * Lo arma {@code VentaMapper.toDetalle}.
 */
public record VentaDetalle(
	Long ventaId,
	Long comercioId,
	LocalDate fechaRegistro,
	List<Item> items,
	double totalPrecioBase,
	double totalImpuestos,
	double totalFinal
) {

	/**
	 * Un item de la venta. Los records se pueden anidar: queda como {@code VentaDetalle.Item}.
	 */
	public record Item(
		Long productoId,
		String descripcion,
		String tipoProducto,
		int cantidad,
		double precioBaseUnitario,
		double impuestosUnitarios,
		double precioFinalUnitario,
		double subtotalFinal
	) {
	}
}
