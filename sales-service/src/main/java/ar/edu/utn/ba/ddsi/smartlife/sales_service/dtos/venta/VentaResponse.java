package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta;

import java.time.LocalDate;

/**
 * DTO de <b>salida</b> de una venta registrada, con sus totales.
 *
 * Los totales los calcula el dominio ({@code Venta}); el service solo los copia al DTO.
 * Ejemplo (caso de prueba obligatorio): Smart TV 50 + Cafetera Express →
 * totalPrecioBase 200, totalImpuestos 134.05, totalFinal 334.05.
 */
public record VentaResponse(
	Long id,
	Long comercioId,
	LocalDate fechaRegistro,
	double totalPrecioBase,
	double totalImpuestos,
	double totalFinal
) {
}
