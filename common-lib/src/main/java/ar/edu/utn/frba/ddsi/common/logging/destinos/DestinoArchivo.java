package ar.edu.utn.frba.ddsi.common.logging.destinos;

import ar.edu.utn.frba.ddsi.common.logging.ConfiguracionLogging;
import ar.edu.utn.frba.ddsi.common.logging.DestinoLog;
import ar.edu.utn.frba.ddsi.common.logging.FabricaDestinoLog;
import ar.edu.utn.frba.ddsi.common.logging.RegistroError;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Destino "archivo" (§7.3): persiste el error en un archivo configurable.
 * <ul>
 *   <li>Si el archivo (o su carpeta) no existe, se crea.</li>
 *   <li>Los registros se <b>agregan al final</b> ({@code APPEND}), sin sobrescribir lo anterior.</li>
 * </ul>
 * {@code synchronized}: si dos requests fallan a la vez, sus registros no se mezclan.
 */
public class DestinoArchivo implements DestinoLog {

	private final Path ruta;

	public DestinoArchivo(Path ruta) {
		this.ruta = ruta;
	}

	@Override
	public synchronized void registrar(RegistroError registro) {
		try {
			if (ruta.getParent() != null) {
				Files.createDirectories(ruta.getParent());
			}
			Files.writeString(ruta, registro.formatear(), StandardCharsets.UTF_8,
				StandardOpenOption.CREATE, StandardOpenOption.APPEND);
		} catch (IOException e) {
			throw new UncheckedIOException("No se pudo escribir en " + ruta, e);
		}
	}

	/** Fábrica registrada en META-INF/services. Usa {@code smartlife.logging.archivo.ruta}. */
	public static class Fabrica implements FabricaDestinoLog {

		@Override
		public String tipo() {
			return "archivo";
		}

		@Override
		public DestinoLog crear(ConfiguracionLogging configuracion) {
			return new DestinoArchivo(Path.of(configuracion.get("archivo.ruta", "logs/errores.log")));
		}
	}
}
