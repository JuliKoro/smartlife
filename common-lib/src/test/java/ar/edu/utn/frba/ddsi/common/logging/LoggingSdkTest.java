package ar.edu.utn.frba.ddsi.common.logging;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Casos de prueba obligatorios del Logging SDK (caso práctico §7.8), salvo MongoDB y MySQL,
 * que quedan para cuando se vea persistencia.
 */
class LoggingSdkTest {

	private final PrintStream salidaOriginal = System.out;
	private final ByteArrayOutputStream consola = new ByteArrayOutputStream();

	@BeforeEach
	void capturarConsola() {
		System.setOut(new PrintStream(consola, true));
		DestinoEnMemoria.REGISTROS.clear();
	}

	@AfterEach
	void restaurarConsola() {
		System.setOut(salidaOriginal);
		System.clearProperty("smartlife.logging.destinos");
	}

	private static Properties config(String destinos) {
		Properties propiedades = new Properties();
		propiedades.setProperty("smartlife.logging.servicio", "sales-service");
		propiedades.setProperty("smartlife.logging.destinos", destinos);
		return propiedades;
	}

	@Test
	void caso1_registraUnaExcepcionEnConsola() {
		Logger logger = LoggerFactory.create(config("consola"));

		logger.log(new IllegalStateException("se rompió algo"));

		String salida = consola.toString();
		assertTrue(salida.contains("[sales-service]"));
		assertTrue(salida.contains("java.lang.IllegalStateException: se rompió algo"));
		assertTrue(salida.contains("at ar.edu.utn.frba"), "debe incluir el stack trace");
	}

	@Test
	void caso2_registraEnArchivoCreandoloYSinSobrescribir(@TempDir Path carpeta) throws IOException {
		Path archivo = carpeta.resolve("logs/errores.log"); // la carpeta "logs" todavía no existe
		Properties propiedades = config("archivo");
		propiedades.setProperty("smartlife.logging.archivo.ruta", archivo.toString());
		Logger logger = LoggerFactory.create(propiedades);

		logger.log(new RuntimeException("primer error"));
		logger.log(new RuntimeException("segundo error"));

		String contenido = Files.readString(archivo);
		assertTrue(contenido.contains("primer error"));
		assertTrue(contenido.contains("segundo error"));
	}

	@Test
	void caso5_cambiaElDestinoSinModificarElCodigoCliente() {
		// Mismo "código cliente" (create + log); solo cambia la configuración externa
		System.setProperty("smartlife.logging.destinos", "memoria");
		Logger logger = LoggerFactory.create(config("consola"));

		logger.log(new RuntimeException("error"));

		assertEquals(1, DestinoEnMemoria.REGISTROS.size());
		assertFalse(consola.toString().contains("error"), "la propiedad de sistema pisa al archivo");
	}

	@Test
	void caso6_agregaUnDestinoNuevoSinModificarLaInterfazLogger() {
		Logger logger = LoggerFactory.create(config("consola,memoria"));

		logger.log(new IllegalArgumentException("dato inválido"));

		RegistroError registro = DestinoEnMemoria.REGISTROS.getFirst();
		assertEquals("sales-service", registro.servicio());
		assertEquals("java.lang.IllegalArgumentException", registro.tipoExcepcion());
		assertEquals("dato inválido", registro.mensaje());
		assertTrue(consola.toString().contains("dato inválido"), "también se registra en consola");
	}

	@Test
	void unDestinoDesconocidoSeInformaAlCrearElLogger() {
		IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
			() -> LoggerFactory.create(config("postgres")));
		assertTrue(error.getMessage().contains("postgres"));
	}
}
