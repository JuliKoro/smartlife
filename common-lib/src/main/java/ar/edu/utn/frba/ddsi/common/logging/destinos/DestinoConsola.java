package ar.edu.utn.frba.ddsi.common.logging.destinos;

import ar.edu.utn.frba.ddsi.common.logging.ConfiguracionLogging;
import ar.edu.utn.frba.ddsi.common.logging.DestinoLog;
import ar.edu.utn.frba.ddsi.common.logging.FabricaDestinoLog;
import ar.edu.utn.frba.ddsi.common.logging.RegistroError;

import java.io.PrintStream;

/**
 * Destino "consola": muestra el error formateado en la salida estándar (§7.3).
 */
public class DestinoConsola implements DestinoLog {

	private final PrintStream salida;

	public DestinoConsola() {
		this(System.out);
	}

	public DestinoConsola(PrintStream salida) {
		this.salida = salida;
	}

	@Override
	public void registrar(RegistroError registro) {
		salida.print(registro.formatear());
	}

	/** Fábrica registrada en META-INF/services. Se elige con {@code destinos=consola}. */
	public static class Fabrica implements FabricaDestinoLog {

		@Override
		public String tipo() {
			return "consola";
		}

		@Override
		public DestinoLog crear(ConfiguracionLogging configuracion) {
			return new DestinoConsola();
		}
	}
}
