package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Observador para SVIBAA (Servicio de Verificación de Impuestos Bien Aplicados), que verifica
 * si los impuestos se calcularon bien. Se integrará con una <b>API REST</b> cuya interfaz
 * todavía no se conoce.
 *
 * Por ahora es un stub: solo cuenta las notificaciones recibidas (lo usan los tests).
 */
@Getter
@RequiredArgsConstructor
public class ObservadorSvibaa implements ObservadorVenta {
    @Getter
    private long cantLlamadas = 0;

	@Override
	public void serNotificadoDe(Venta venta) {
        //TODO: pendiente de integración real
		cantLlamadas++;
	}
}
