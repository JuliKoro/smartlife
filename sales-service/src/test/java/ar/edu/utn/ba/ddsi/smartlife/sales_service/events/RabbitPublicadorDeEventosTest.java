package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaDetalle;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.AmqpConnectException;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

/**
 * Test unitario del publicador de RabbitMQ: se usa un RabbitTemplate <b>mock</b> para
 * verificar a qué exchange y con qué routing key se publica, sin un broker real.
 */
class RabbitPublicadorDeEventosTest {

	private final VentaDetalle venta = new VentaDetalle(7L, 1L, LocalDate.of(2026, 4, 15), List.of(), 100, 87, 187);

	@Test
	void publicaVentaRegistradaEnElTopicoEventos() {
		RabbitTemplate rabbitTemplate = mock(RabbitTemplate.class);

		new RabbitPublicadorDeEventos(rabbitTemplate).publicarVentaRegistrada(venta);

		verify(rabbitTemplate).convertAndSend(eq("eventos"), eq("venta.registrada"), eq(venta), any(MessagePostProcessor.class));
	}

	@Test
	void siElBrokerEstaCaidoNoPropagaElError() {
		RabbitTemplate rabbitTemplate = mock(RabbitTemplate.class);
		doThrow(new AmqpConnectException(new RuntimeException("broker caído")))
			.when(rabbitTemplate).convertAndSend(any(String.class), any(String.class), any(Object.class), any(MessagePostProcessor.class));

		// No lanza excepción: la venta ya se registró, el error queda en el log
		new RabbitPublicadorDeEventos(rabbitTemplate).publicarVentaRegistrada(venta);
	}
}
