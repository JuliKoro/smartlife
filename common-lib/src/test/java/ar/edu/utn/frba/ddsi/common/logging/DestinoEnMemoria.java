package ar.edu.utn.frba.ddsi.common.logging;

import java.util.ArrayList;
import java.util.List;

/**
 * Destino "nuevo" que solo existe en los tests. Sirve para comprobar el caso de prueba 6:
 * agregar un destino sin modificar la interfaz Logger ni el LoggerFactory. Se registra en
 * src/test/resources/META-INF/services, igual que haría un destino PostgreSQL en su propio jar.
 */
public class DestinoEnMemoria implements DestinoLog {

	public static final List<RegistroError> REGISTROS = new ArrayList<>();

	@Override
	public void registrar(RegistroError registro) {
		REGISTROS.add(registro);
	}

	public static class Fabrica implements FabricaDestinoLog {

		@Override
		public String tipo() {
			return "memoria";
		}

		@Override
		public DestinoLog crear(ConfiguracionLogging configuracion) {
			return new DestinoEnMemoria();
		}
	}
}
