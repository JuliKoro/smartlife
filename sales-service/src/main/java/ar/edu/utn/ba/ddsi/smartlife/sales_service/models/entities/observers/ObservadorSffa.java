package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Observador para SFFA (Servicio de Facturación Ficticia Argentina), que verifica si el
 * comercio facturó correctamente. Según el enunciado se integra con su <b>SDK de Java</b>.
 *
 * Por ahora es un stub: solo cuenta las notificaciones recibidas (lo usan los tests).
 */
@Getter
@RequiredArgsConstructor
public class ObservadorSffa implements ObservadorVenta {
    @Getter
    private long cantLlamadas;

	@Override
	public void serNotificadoDe(Venta venta) {
        //TODO: pendiente de integración real
		cantLlamadas++;
	}

}
