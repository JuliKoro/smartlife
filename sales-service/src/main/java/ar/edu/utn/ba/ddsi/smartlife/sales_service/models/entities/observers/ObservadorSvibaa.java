package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Observador para SVIBAA (Servicio de Verificación de Impuestos Bien Aplicados), que verifica
 * si los impuestos se calcularon bien. Se integra con una <b>API REST</b>.
 *
 * Delega la llamada HTTP en un {@link SvibaaAdapter} (patrón Adapter), igual que
 * {@link ObservadorSffa} con SFFA.
 */
@RequiredArgsConstructor
public class ObservadorSvibaa implements ObservadorVenta {

	private final SvibaaAdapter svibaa;

	@Getter
	private long cantLlamadas; // cuántas ventas recibió (lo usan los tests)

	@Override
	public void serNotificadoDe(Venta venta) {
		cantLlamadas++;
		svibaa.informarVenta(venta);
	}
}
