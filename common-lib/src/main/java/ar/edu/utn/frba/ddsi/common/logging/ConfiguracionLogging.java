package ar.edu.utn.frba.ddsi.common.logging;

import java.util.Arrays;
import java.util.List;
import java.util.Properties;

/**
 * Configuración del SDK, leída de parámetros externos (§7.4): un archivo .properties y,
 * con prioridad, las propiedades de sistema de la JVM ({@code -Dclave=valor}).
 */
public class ConfiguracionLogging {

	public static final String PREFIJO = "smartlife.logging.";

	private final Properties propiedades;

	public ConfiguracionLogging(Properties propiedades) {
		this.propiedades = propiedades;
	}

	/** Valor de {@code smartlife.logging.<clave>}; una propiedad de sistema pisa al archivo. */
	public String get(String clave, String porDefecto) {
		String nombre = PREFIJO + clave;
		return System.getProperty(nombre, propiedades.getProperty(nombre, porDefecto));
	}

	public String servicio() {
		return get("servicio", "servicio-desconocido");
	}

	public List<String> destinos() {
		return Arrays.stream(get("destinos", "consola").split(","))
			.map(String::trim)
			.filter(destino -> !destino.isEmpty())
			.toList();
	}
}
