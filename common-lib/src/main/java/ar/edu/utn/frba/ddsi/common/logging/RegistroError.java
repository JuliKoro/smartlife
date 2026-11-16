package ar.edu.utn.frba.ddsi.common.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;

/**
 * Información mínima que se registra de cada error (§7.2): fecha y hora, tipo de excepción,
 * mensaje, stack trace y nombre del servicio que lo generó.
 *
 * Es un record (inmutable): se arma una vez y se entrega igual a todos los destinos.
 */
public record RegistroError(
	LocalDateTime fechaHora,
	String tipoExcepcion,
	String mensaje,
	String stackTrace,
	String servicio
) {

	public static RegistroError de(Exception exception, String servicio) {
		StringWriter stackTrace = new StringWriter();
		exception.printStackTrace(new PrintWriter(stackTrace));
		return new RegistroError(
			LocalDateTime.now(),
			exception.getClass().getName(),
			exception.getMessage(),
			stackTrace.toString(),
			servicio
		);
	}

	/** Formato de texto común para los destinos que escriben líneas (consola, archivo). */
	public String formatear() {
		return "[%s] [%s] %s: %s%n%s".formatted(fechaHora, servicio, tipoExcepcion, mensaje, stackTrace);
	}
}
