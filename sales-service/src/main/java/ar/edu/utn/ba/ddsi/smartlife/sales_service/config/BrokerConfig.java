package ar.edu.utn.ba.ddsi.smartlife.sales_service.config;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.events.EventosSmartLife;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración del broker de eventos (RabbitMQ). Solo se activa con
 * {@code smartlife.broker.enabled=true}.
 *
 * <ul>
 *   <li>{@link TopicExchange} "eventos": declara el tópico común de SmartLife. Spring lo crea en
 *       RabbitMQ al conectarse si todavía no existe. {@code durable = true}: sobrevive a un
 *       reinicio del broker.</li>
 *   <li>{@link MessageConverter} JSON: Spring Boot lo usa en el RabbitTemplate para convertir
 *       los objetos a JSON (el enunciado pide el detalle de la venta "en formato JSON").</li>
 * </ul>
 *
 * Los datos de conexión (host, puerto, usuario) van en {@code spring.rabbitmq.*} del
 * application.yaml. Para levantar RabbitMQ localmente: {@code docker compose up -d rabbitmq}.
 */
@Configuration
@ConditionalOnProperty(name = "smartlife.broker.enabled", havingValue = "true")
public class BrokerConfig {

	@Bean
	public TopicExchange exchangeEventos() {
		return new TopicExchange(EventosSmartLife.EXCHANGE_EVENTOS, true, false);
	}

	@Bean
	public MessageConverter mensajesEnJson() {
		return new JacksonJsonMessageConverter();
	}
}
