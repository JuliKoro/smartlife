package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;

/**
 * Interfaz de los interesados en las ventas (patrón Observer).
 *
 * El comercio solo conoce esta interfaz, no a cada servicio externo. Para agregar un
 * interesado nuevo se crea otra clase que la implemente, sin tocar Comercio.
 */
public interface ObservadorVenta {

	void serNotificadoDe(Venta venta);

}
