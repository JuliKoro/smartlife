package ar.edu.utn.ba.ddsi.smartlife.sales_service.integrations;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.integrations.svibaa.SvibaaRestAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers.VentaMapper;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos.EO;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos.IVA;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.TipoProducto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.ItemVenta;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

/**
 * Test del adapter REST de SVIBAA sin levantar Spring ni un servidor real.
 * {@link MockRestServiceServer} intercepta las llamadas del RestClient y permite verificar
 * a qué URL se llamó y con qué body.
 */
class SvibaaRestAdapterTest {

	private RestClient.Builder builder;
	private MockRestServiceServer servidorSvibaa;
	private Venta venta;

	@BeforeEach
	void setUp() {
		builder = RestClient.builder();
		servidorSvibaa = MockRestServiceServer.bindTo(builder).build();

		IVA.setPorcentaje(0.21);
		EO.setFactorPrecioBase(0.5);
		EO.setCoeficienteGanancias(4);
		EO.setGananciasImpositivas(4);
		TipoProducto electronico = new TipoProducto(2L, "Electrónico");
		electronico.agregarImpuestos(new IVA(), new EO());
		Producto tv = new Producto(10L, electronico, 100, "Smart TV 50");
		Comercio comercio = new Comercio(1L);
		comercio.agregarProducto(tv);
		venta = new Venta(5L);
		venta.agregarItem(new ItemVenta(tv, 2));
		comercio.agregarVenta(venta);
	}

	@Test
	void informaLaVentaConSuDetalleEnJson() {
		servidorSvibaa.expect(requestTo("http://svibaa.test/ventas"))
			.andExpect(method(HttpMethod.POST))
			.andExpect(jsonPath("$.ventaId").value(5))
			.andExpect(jsonPath("$.comercioId").value(1))
			.andExpect(jsonPath("$.items[0].tipoProducto").value("Electrónico"))
			.andExpect(jsonPath("$.items[0].impuestosUnitarios").value(87.0))
			.andExpect(jsonPath("$.totalFinal").value(374.0))
			.andRespond(withSuccess());

		new SvibaaRestAdapter(builder, new VentaMapper(), "http://svibaa.test").informarVenta(venta);

		servidorSvibaa.verify();
	}

	@Test
	void siSvibaaFallaLaVentaNoSeInterrumpe() {
		servidorSvibaa.expect(requestTo("http://svibaa.test/ventas"))
			.andRespond(withStatus(HttpStatus.SERVICE_UNAVAILABLE));

		// No lanza excepción: el adapter registra el error en el log y sigue
		new SvibaaRestAdapter(builder, new VentaMapper(), "http://svibaa.test").informarVenta(venta);

		servidorSvibaa.verify();
	}
}
