package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;

/**
 * Lo que el dominio necesita de SFFA: poder informarle una venta.
 *
 * <b>Patrón Adapter:</b> SFFA ofrece su propio SDK de Java, con su propia interfaz. El dominio
 * no depende de ese SDK sino de esta interfaz, que define el dominio con sus propios términos.
 * La clase que la implementa (en el paquete {@code integrations.sffa}) "adapta" las llamadas a
 * lo que espera el SDK. Si el SDK cambia, solo cambia el adapter.
 *
 * También es <b>inversión de dependencias</b> (la D de SOLID): el dominio define la interfaz y
 * la infraestructura la implementa. Y facilita los tests: se puede pasar un adapter falso.
 */
@FunctionalInterface
public interface SffaAdapter {

	void informarVenta(Venta venta);
}
