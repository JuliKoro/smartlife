package ar.edu.utn.frba.ddsi.common.logging;

import java.util.List;

/**
 * Implementación del {@link Logger}: arma el {@link RegistroError} y lo entrega a cada destino.
 *
 * No es pública: el cliente nunca la conoce, la obtiene a través de {@link LoggerFactory}.
 * Si un destino falla, se avisa por la salida de error y se sigue con los demás: registrar un
 * error nunca debería romper la aplicación.
 */
class LoggerMultiDestino implements Logger {

	private final String servicio;
	private final List<DestinoLog> destinos;

	LoggerMultiDestino(String servicio, List<DestinoLog> destinos) {
		this.servicio = servicio;
		this.destinos = List.copyOf(destinos);
	}

	@Override
	public void log(Exception exception) {
		RegistroError registro = RegistroError.de(exception, servicio);
		for (DestinoLog destino : destinos) {
			try {
				destino.registrar(registro);
			} catch (RuntimeException fallaDelDestino) {
				System.err.println("[Logging SDK] Falló el destino " + destino.getClass().getSimpleName()
					+ ": " + fallaDelDestino.getMessage());
			}
		}
	}
}
