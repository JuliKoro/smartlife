package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * Verifica que la implementación de PublicadorDeEventos se elige por configuración.
 * Levantar el contexto no necesita un RabbitMQ real: la conexión se abre recién al publicar.
 */
class ConfiguracionBrokerTest {

	@Nested
	@SpringBootTest
	class SinBroker {

		@Autowired
		private PublicadorDeEventos publicador;

		@Test
		void porDefectoLosEventosSoloSeLoguean() {
			assertInstanceOf(LogPublicadorDeEventos.class, publicador);
		}
	}

	@Nested
	@SpringBootTest(properties = "smartlife.broker.enabled=true")
	class ConBroker {

		@Autowired
		private PublicadorDeEventos publicador;

		@Autowired
		private TopicExchange exchangeEventos;

		@Test
		void conElBrokerHabilitadoSePublicaEnRabbitMq() {
			assertInstanceOf(RabbitPublicadorDeEventos.class, publicador);
			assertEquals("eventos", exchangeEventos.getName());
		}
	}
}
