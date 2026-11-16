package ar.edu.utn.frba.ddsi.common.logging;

/**
 * Crea un {@link DestinoLog} a partir de la configuración.
 *
 * Es el punto de extensión del SDK (SPI, <i>Service Provider Interface</i>): cada fábrica se
 * declara en {@code META-INF/services/ar.edu.utn.frba.ddsi.common.logging.FabricaDestinoLog} y
 * {@link LoggerFactory} la descubre con {@link java.util.ServiceLoader}. Un destino nuevo no
 * requiere modificar ninguna clase existente.
 */
public interface FabricaDestinoLog {

	/** Nombre con el que se elige este destino en {@code smartlife.logging.destinos}. */
	String tipo();

	DestinoLog crear(ConfiguracionLogging configuracion);
}
