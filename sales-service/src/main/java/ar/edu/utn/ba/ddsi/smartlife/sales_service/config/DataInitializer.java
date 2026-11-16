package ar.edu.utn.ba.ddsi.smartlife.sales_service.config;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos.EI;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos.EO;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos.IVA;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.ObservadorSffa;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.ObservadorSvibaa;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.SffaAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.SvibaaAdapter;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.TipoProducto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.ComercioRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.TipoProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Seeder: carga datos de prueba cada vez que se levanta la aplicación.
 *
 * Un seeder (de <i>seed</i>, semilla) llena el medio persistente al iniciar el proyecto
 * para tener un set de datos de prueba. Hace falta porque trabajamos con repositorios en
 * memoria: si no, al pedir los tipos de producto siempre estaría vacío.
 * <b>En un sistema productivo real no se hace así.</b>
 *
 * <ul>
 *   <li>{@code @Configuration}: clase de configuración de Spring.</li>
 *   <li>{@code @Bean} sobre un método que devuelve un {@code CommandLineRunner}: Spring lo
 *       registra y lo ejecuta al arrancar. Los parámetros del método (los repositorios) se
 *       los inyecta Spring.</li>
 * </ul>
 *
 * Datos que carga (según las reglas de negocio del enunciado):
 * <ul>
 *   <li>Tipo de producto 1 "Hogar" → IVA + EI.</li>
 *   <li>Tipo de producto 2 "Electrónico" → IVA + EO.</li>
 *   <li>Comercio 1, con los observadores de SFFA y SVIBAA registrados.</li>
 * </ul>
 * Estos IDs son los que se usan en la colección de Postman y en los tests.
 * Los adapters de SFFA y SVIBAA son beans: Spring los inyecta como parámetros del método y
 * acá se los pasa a cada observador al crearlo.
 */
@Configuration
public class DataInitializer {

	public static final long TIPO_HOGAR_ID = 1L;
	public static final long TIPO_ELECTRONICO_ID = 2L;
	public static final long COMERCIO_DEFAULT_ID = 1L;

	@Bean
	public CommandLineRunner seedData(TipoProductoRepository tipoProductoRepository,
									  ComercioRepository comercioRepository,
									  SffaAdapter sffaAdapter,
									  SvibaaAdapter svibaaAdapter) {
		return args -> {
			if (tipoProductoRepository.findById(TIPO_HOGAR_ID).isEmpty()) {
				TipoProducto hogar = new TipoProducto(TIPO_HOGAR_ID, "Hogar");
				hogar.agregarImpuestos(new IVA(), new EI());
				tipoProductoRepository.save(hogar);
			}
			if (tipoProductoRepository.findById(TIPO_ELECTRONICO_ID).isEmpty()) {
				TipoProducto electronico = new TipoProducto(TIPO_ELECTRONICO_ID, "Electrónico");
				electronico.agregarImpuestos(new IVA(), new EO());
				tipoProductoRepository.save(electronico);
			}
			if (comercioRepository.findById(COMERCIO_DEFAULT_ID).isEmpty()) {
				Comercio comercio = new Comercio(COMERCIO_DEFAULT_ID);
				// Interesados en las ventas del comercio (patrón Observer)
				comercio.agregarObservadores(new ObservadorSffa(sffaAdapter), new ObservadorSvibaa(svibaaAdapter));
				comercioRepository.save(comercio);
			}
		};
	}
}
