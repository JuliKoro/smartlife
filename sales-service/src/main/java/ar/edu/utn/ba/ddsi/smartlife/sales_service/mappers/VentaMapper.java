package ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaDetalle;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.ItemVenta;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import org.springframework.stereotype.Component;

/**
 * Transforma una {@link Venta} en DTOs:
 * <ul>
 *   <li>{@link VentaResponse}: respuesta del CU "Registrar ventas" (solo totales).</li>
 *   <li>{@link VentaDetalle}: detalle completo para SVIBAA y para el evento VentaRegistrada.</li>
 * </ul>
 * Los totales y los impuestos los calcula el dominio; el mapper solo los copia.
 */
@Component
public class VentaMapper {

	public VentaResponse toResponse(Venta venta) {
		return new VentaResponse(
			venta.getId(),
			venta.getComercio().getId(),
			venta.getFechaRegistro(),
			venta.totalPrecioBase(),
			venta.totalImpuestos(),
			venta.totalFinal()
		);
	}

	public VentaDetalle toDetalle(Venta venta) {
		return new VentaDetalle(
			venta.getId(),
			venta.getComercio().getId(),
			venta.getFechaRegistro(),
			venta.getItems().stream().map(this::toDetalle).toList(),
			venta.totalPrecioBase(),
			venta.totalImpuestos(),
			venta.totalFinal()
		);
	}

	private VentaDetalle.Item toDetalle(ItemVenta item) {
		Producto producto = item.getProducto();
		return new VentaDetalle.Item(
			producto.getId(),
			producto.getDescripcion(),
			producto.getTipo().getDescripcion(),
			item.getCantidad(),
			producto.getPrecioBase(),
			producto.totalImpuestos(),
			producto.precioFinal(),
			item.totalFinal()
		);
	}
}
