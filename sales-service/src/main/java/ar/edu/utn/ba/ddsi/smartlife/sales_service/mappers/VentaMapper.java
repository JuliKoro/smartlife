package ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import org.springframework.stereotype.Component;

/**
 * Transforma una {@link Venta} en el DTO de salida del CU "Registrar ventas".
 * Los totales los calcula la Venta (dominio); el mapper solo los copia.
 */
@Component
public class VentaMapper {

	public VentaResponse toResponse(Venta venta, Comercio comercio) {
		return new VentaResponse(
			venta.getId(),
			comercio.getId(),
			venta.getFechaRegistro(),
			venta.totalPrecioBase(),
			venta.totalImpuestos(),
			venta.totalFinal()
		);
	}
}
