package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaDetalle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * Publica los eventos en <b>RabbitMQ</b>.
 *
 * {@code @ConditionalOnProperty}: Spring solo crea este bean si en la configuración está
 * {@code smartlife.broker.enabled=true}. Es una forma de elegir la implementación de una
 * interfaz según el ambiente (parecido a los <i>profiles</i> que mencionó el docente).
 *
 * {@link RabbitTemplate} es la clase de Spring AMQP para enviar mensajes. Con el
 * MessageConverter JSON configurado en {@code config.BrokerConfig}, el record
 * {@link VentaDetalle} se serializa a JSON automáticamente.
 */
@Slf4j
@Component
@ConditionalOnProperty(name = "smartlife.broker.enabled", havingValue = "true")
public class RabbitPublicadorDeEventos implements PublicadorDeEventos {

	private final RabbitTemplate rabbitTemplate;

	public RabbitPublicadorDeEventos(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

	@Override
	public void publicarVentaRegistrada(VentaDetalle venta) {
		try {
			rabbitTemplate.convertAndSend(
				EventosSmartLife.EXCHANGE_EVENTOS,
				EventosSmartLife.ROUTING_KEY_VENTA_REGISTRADA,
				venta,
				mensaje -> { // MessagePostProcessor: agrega el nombre del evento como header
					mensaje.getMessageProperties().setHeader(EventosSmartLife.HEADER_TIPO_EVENTO, EventosSmartLife.VENTA_REGISTRADA);
					return mensaje;
				});
			log.info("[Broker] {} publicado (venta {})", EventosSmartLife.VENTA_REGISTRADA, venta.ventaId());
		} catch (AmqpException ex) {
			// La venta ya quedó registrada: si el broker está caído no se deshace, pero el evento
			// se pierde. En un sistema real se usaría el patrón "outbox" para reintentarlo.
			log.error("[Broker] No se pudo publicar {} de la venta {}: {}",
				EventosSmartLife.VENTA_REGISTRADA, venta.ventaId(), ex.getMessage());
		}
	}
}
