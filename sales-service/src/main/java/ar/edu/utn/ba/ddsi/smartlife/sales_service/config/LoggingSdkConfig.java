package ar.edu.utn.ba.ddsi.smartlife.sales_service.config;

import ar.edu.utn.frba.ddsi.common.logging.Logger;
import ar.edu.utn.frba.ddsi.common.logging.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Expone el Logger del <b>Logging SDK</b> (common-lib) como bean de Spring.
 *
 * El SDK es Java puro: no sabe nada de Spring. Con un método {@code @Bean} lo creamos una sola
 * vez con {@code LoggerFactory.create()} (que lee {@code logging-sdk.properties}) y Spring lo
 * inyecta donde se necesite, por ejemplo en el GlobalExceptionHandler.
 *
 * Ojo: no confundir este Logger (registro de excepciones en los destinos del SDK) con el
 * logger de SLF4J que genera {@code @Slf4j} (mensajes informativos de la aplicación).
 */
@Configuration
public class LoggingSdkConfig {

	@Bean
	public Logger registroDeErrores() {
		return LoggerFactory.create();
	}
}
