package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaDetalle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * Implementación por defecto: no publica en ningún broker, solo deja el evento en el log.
 *
 * {@code matchIfMissing = true}: se usa cuando {@code smartlife.broker.enabled} es false o no
 * está configurada. Así el servicio y los tests funcionan sin tener RabbitMQ levantado.
 */
@Slf4j
@Component
@ConditionalOnProperty(name = "smartlife.broker.enabled", havingValue = "false", matchIfMissing = true)
public class LogPublicadorDeEventos implements PublicadorDeEventos {

	@Override
	public void publicarVentaRegistrada(VentaDetalle venta) {
		log.info("[Broker deshabilitado] {} → {}/{}: {}", EventosSmartLife.VENTA_REGISTRADA,
			EventosSmartLife.EXCHANGE_EVENTOS, EventosSmartLife.ROUTING_KEY_VENTA_REGISTRADA, venta);
	}
}
