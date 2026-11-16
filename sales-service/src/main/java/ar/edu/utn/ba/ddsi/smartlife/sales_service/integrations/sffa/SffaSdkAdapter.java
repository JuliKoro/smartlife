package ar.edu.utn.ba.ddsi.smartlife.sales_service.integrations.sffa;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.SffaAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Adapter hacia SFFA (Servicio de Facturación Ficticia Argentina).
 *
 * Según el enunciado, SFFA brinda un <b>SDK para Java</b> "disponible en su repositorio".
 * Todavía no tenemos ese SDK, así que este adapter <b>simula</b> la llamada dejándola en el
 * log. Cuando esté disponible: se agrega la dependencia al pom y se reemplaza el cuerpo de
 * {@link #informarVenta} por la llamada al SDK, traduciendo la {@link Venta} a lo que pida.
 * Ni el observador ni el dominio cambian: esa es la gracia del Adapter.
 */
@Slf4j
@Component
public class SffaSdkAdapter implements SffaAdapter {

	@Override
	public void informarVenta(Venta venta) {
		try {
			// TODO: reemplazar por la llamada real al SDK de SFFA cuando esté disponible
			log.info("[SFFA] Venta {} del comercio {} informada (simulado): total {}",
				venta.getId(), venta.getComercio().getId(), venta.totalFinal());
		} catch (RuntimeException ex) {
			// Un problema con SFFA no debe impedir registrar la venta
			log.error("[SFFA] No se pudo informar la venta {}", venta.getId(), ex);
		}
	}
}
