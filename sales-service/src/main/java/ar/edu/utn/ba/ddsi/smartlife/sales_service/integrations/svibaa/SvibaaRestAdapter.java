package ar.edu.utn.ba.ddsi.smartlife.sales_service.integrations.svibaa;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers.VentaMapper;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.SvibaaAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/**
 * Adapter hacia SVIBAA (Servicio de Verificación de Impuestos Bien Aplicados) por <b>API REST</b>.
 *
 * Acá el Sales Service actúa como <b>cliente</b> de otra API (lo inverso a los controllers,
 * donde somos el servidor). Se usa {@link RestClient}, el cliente HTTP de Spring.
 *
 * Como la interfaz de SVIBAA "aún está en etapa de desarrollo", se asume un contrato simple:
 * {@code POST {url}/ventas} con el detalle de la venta en JSON ({@code VentaDetalle}).
 * La URL se configura en {@code application.yaml} ({@code smartlife.integrations.svibaa.url});
 * si está vacía, la integración está deshabilitada y solo se deja constancia en el log.
 */
@Slf4j
@Component
public class SvibaaRestAdapter implements SvibaaAdapter {

	private final RestClient restClient;
	private final VentaMapper ventaMapper;
	private final boolean habilitado;

	// @Value inyecta un valor de configuración (application.yaml); ":" indica el valor por defecto.
	// RestClient.Builder lo provee Spring Boot ya configurado (por ejemplo, con Jackson para JSON).
	public SvibaaRestAdapter(RestClient.Builder restClientBuilder,
							 VentaMapper ventaMapper,
							 @Value("${smartlife.integrations.svibaa.url:}") String url) {
		this.habilitado = !url.isBlank();
		this.restClient = habilitado ? restClientBuilder.baseUrl(url).build() : null;
		this.ventaMapper = ventaMapper;
	}

	@Override
	public void informarVenta(Venta venta) {
		if (!habilitado) {
			log.info("[SVIBAA] Integración deshabilitada (sin URL configurada). Venta {} no enviada.", venta.getId());
			return;
		}
		try {
			restClient.post()
				.uri("/ventas")
				.contentType(MediaType.APPLICATION_JSON)
				.body(ventaMapper.toDetalle(venta)) // RestClient serializa el record a JSON
				.retrieve()
				.toBodilessEntity();
			log.info("[SVIBAA] Venta {} informada", venta.getId());
		} catch (RestClientException ex) {
			// Si SVIBAA está caído o responde error, la venta igual queda registrada
			log.error("[SVIBAA] No se pudo informar la venta {}: {}", venta.getId(), ex.getMessage());
		}
	}
}
