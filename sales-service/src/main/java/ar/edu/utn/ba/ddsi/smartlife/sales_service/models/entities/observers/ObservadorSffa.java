package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Observador para SFFA (Servicio de Facturación Ficticia Argentina), que verifica si el
 * comercio facturó correctamente. Según el enunciado se integra con su <b>SDK de Java</b>.
 *
 * No habla directamente con el SDK: delega en un {@link SffaAdapter} (patrón Adapter).
 * El observador queda como pieza de dominio pura y testeable; el detalle técnico de la
 * integración vive en el adapter.
 *
 * {@code @RequiredArgsConstructor} (Lombok) genera el constructor con los atributos
 * {@code final}: {@code new ObservadorSffa(adapter)}.
 */
@RequiredArgsConstructor
public class ObservadorSffa implements ObservadorVenta {

	private final SffaAdapter sffa;

	@Getter
	private long cantLlamadas; // cuántas ventas recibió (lo usan los tests)

	@Override
	public void serNotificadoDe(Venta venta) {
		cantLlamadas++;
		sffa.informarVenta(venta);
	}
}
