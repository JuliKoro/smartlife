package ar.edu.utn.frba.ddsi.common.logging;

/**
 * API pública del Logging SDK, tal cual la sugiere el enunciado (§7.5).
 *
 * El cliente no conoce la implementación concreta: obtiene un Logger con
 * {@link LoggerFactory#create()} y solo llama a {@code log}.
 */
public interface Logger {

	void log(Exception exception);
}
