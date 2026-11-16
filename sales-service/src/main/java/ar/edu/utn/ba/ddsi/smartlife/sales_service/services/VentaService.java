package ar.edu.utn.ba.ddsi.smartlife.sales_service.services;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaResponse;

/**
 * Contrato del caso de uso "Registrar ventas".
 *
 * Solo tiene {@code create} porque es lo único que pide el caso de uso.
 * KISS y YAGNI: "si el caso de uso lo amerita, lo hago; si no, no hago cosas de más".
 */
public interface VentaService {

	VentaResponse create(VentaCreateRequest request);
}
