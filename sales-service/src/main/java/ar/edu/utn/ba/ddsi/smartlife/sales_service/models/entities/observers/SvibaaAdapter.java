package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;

/**
 * Lo que el dominio necesita de SVIBAA: informarle una venta para que verifique los impuestos.
 *
 * <b>Patrón Adapter</b>, igual que {@link SffaAdapter}: SVIBAA expone una API REST cuya
 * interfaz todavía no se conoce. El dominio solo depende de esta interfaz, y la implementación
 * (en {@code integrations.svibaa}) se encarga de la llamada HTTP. Cuando se publique la API
 * real, se ajusta el adapter sin tocar el dominio.
 */
@FunctionalInterface
public interface SvibaaAdapter {

	void informarVenta(Venta venta);
}
