package ar.edu.utn.frba.ddsi.common.logging;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.ServiceLoader;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Punto de entrada del SDK: arma un {@link Logger} según la configuración.
 *
 * Patrón <b>Factory</b>: el cliente pide un Logger sin saber qué clase concreta recibe ni con
 * qué destinos. Para cambiar el destino se cambia la configuración, no el código cliente.
 */
public final class LoggerFactory {

	public static final String ARCHIVO_CONFIGURACION = "logging-sdk.properties";

	private LoggerFactory() {
	}

	/** Crea un Logger con la configuración de {@code logging-sdk.properties} del classpath. */
	public static Logger create() {
		return create(leerArchivoDeConfiguracion());
	}

	/** Crea un Logger con la configuración indicada (útil para tests o para configurar por código). */
	public static Logger create(Properties propiedades) {
		ConfiguracionLogging configuracion = new ConfiguracionLogging(propiedades);
		Map<String, FabricaDestinoLog> fabricas = fabricasDisponibles();

		List<DestinoLog> destinos = configuracion.destinos().stream()
			.map(tipo -> {
				FabricaDestinoLog fabrica = fabricas.get(tipo);
				if (fabrica == null) {
					throw new IllegalArgumentException("Destino de logging desconocido: '" + tipo
						+ "'. Disponibles: " + fabricas.keySet());
				}
				return fabrica.crear(configuracion);
			})
			.toList();

		return new LoggerMultiDestino(configuracion.servicio(), destinos);
	}

	// ServiceLoader recorre los META-INF/services de todo el classpath y crea cada fábrica declarada
	private static Map<String, FabricaDestinoLog> fabricasDisponibles() {
		return ServiceLoader.load(FabricaDestinoLog.class).stream()
			.map(ServiceLoader.Provider::get)
			.collect(Collectors.toMap(FabricaDestinoLog::tipo, Function.identity()));
	}

	private static Properties leerArchivoDeConfiguracion() {
		Properties propiedades = new Properties();
		try (InputStream archivo = Thread.currentThread().getContextClassLoader().getResourceAsStream(ARCHIVO_CONFIGURACION)) {
			if (archivo != null) {
				propiedades.load(archivo);
			}
		} catch (IOException e) {
			throw new UncheckedIOException("No se pudo leer " + ARCHIVO_CONFIGURACION, e);
		}
		return propiedades;
	}
}
