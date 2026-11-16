package ar.edu.utn.ba.ddsi.smartlife.sales_service.integrations;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaDetalle;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.events.PublicadorDeEventos;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.SffaAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.SvibaaAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Verifica de punta a punta que, al registrar una venta por la API, el comercio del seeder
 * notifica a SFFA y SVIBAA (patrón Observer + Adapter) y que se publica el evento
 * VentaRegistrada con el detalle de la venta.
 *
 * {@code @MockitoBean} reemplaza los adapters reales por <b>mocks</b> de Mockito dentro del
 * contexto de Spring, para poder verificar que se los llamó sin depender de los sistemas externos.
 */
@SpringBootTest
class ObservadoresVentaIntegrationTest {

	@MockitoBean
	private SffaAdapter sffaAdapter;

	@MockitoBean
	private SvibaaAdapter svibaaAdapter;

	@MockitoBean
	private PublicadorDeEventos publicadorDeEventos;

	@Autowired
	private WebApplicationContext context;

	@Test
	void registrarVenta_notificaASffaYSvibaaConLaVentaYaGuardada() throws Exception {
		MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

		String producto = mockMvc.perform(post("/sales-service/productos")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{"comercioId": 1, "tipoProductoId": 2, "precioBase": 100.0, "descripcion": "Smart TV 50"}
					"""))
			.andExpect(status().isCreated())
			.andReturn().getResponse().getContentAsString();
		long productoId = JsonPath.<Number>read(producto, "$.data.id").longValue();

		mockMvc.perform(post("/sales-service/ventas")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{"comercioId": 1, "items": [{"productoId": %d, "cantidad": 1}]}
					""".formatted(productoId)))
			.andExpect(status().isCreated());

		ArgumentCaptor<Venta> ventaSffa = ArgumentCaptor.forClass(Venta.class);
		verify(sffaAdapter).informarVenta(ventaSffa.capture());
		verify(svibaaAdapter).informarVenta(ventaSffa.getValue());

		// La venta se notifica después de guardarla: ya tiene id y conoce a su comercio
		assertEquals(1L, ventaSffa.getValue().getComercio().getId());
		assertEquals(187.0, ventaSffa.getValue().totalFinal(), 0.01);
		assertEquals(true, ventaSffa.getValue().getId() != null);

		// Evento VentaRegistrada con el detalle completo
		ArgumentCaptor<VentaDetalle> evento = ArgumentCaptor.forClass(VentaDetalle.class);
		verify(publicadorDeEventos).publicarVentaRegistrada(evento.capture());
		assertEquals(ventaSffa.getValue().getId(), evento.getValue().ventaId());
		assertEquals(1L, evento.getValue().comercioId());
		assertEquals("Smart TV 50", evento.getValue().items().get(0).descripcion());
		assertEquals(87.0, evento.getValue().totalImpuestos(), 0.01);
	}
}
