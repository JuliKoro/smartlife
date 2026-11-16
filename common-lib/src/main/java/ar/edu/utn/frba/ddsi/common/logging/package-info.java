/**
 * <h2>Logging SDK de SmartLife</h2>
 *
 * Componente <b>transversal</b> (caso práctico §2.2 y §7): registra las excepciones que ocurren
 * en cualquier servicio. No es un dominio de negocio: se embebe como librería dentro de cada
 * servicio. Por eso es Java puro, sin Spring, para poder reutilizarlo en cualquier proyecto.
 *
 * <h3>Uso (API pública sugerida por el enunciado)</h3>
 * <pre>
 *   Logger logger = LoggerFactory.create();
 *   logger.log(e);
 * </pre>
 * El cliente solo conoce la interfaz {@link ar.edu.utn.frba.ddsi.common.logging.Logger}; nunca
 * la implementación ni los destinos concretos.
 *
 * <h3>Configuración externa</h3>
 * {@code LoggerFactory.create()} lee {@code logging-sdk.properties} del classpath. Cada clave se
 * puede pisar con una propiedad de sistema ({@code -Dsmartlife.logging.destinos=archivo}), así
 * se cambia el destino <b>sin modificar el código cliente</b>.
 * <pre>
 *   smartlife.logging.servicio=sales-service
 *   smartlife.logging.destinos=consola,archivo
 *   smartlife.logging.archivo.ruta=logs/errores.log
 * </pre>
 *
 * <h3>Extensibilidad (Open/Closed)</h3>
 * Cada destino es una implementación de {@code DestinoLog} creada por una
 * {@code FabricaDestinoLog}. Las fábricas se descubren con {@link java.util.ServiceLoader}
 * (SPI de Java), leyendo los archivos {@code META-INF/services}. Para agregar un destino nuevo
 * (por ejemplo, PostgreSQL) alcanza con una clase nueva y una línea en ese archivo: no se toca
 * {@code Logger}, ni {@code LoggerFactory}, ni el código de los servicios.
 *
 * Destinos incluidos: {@code consola} y {@code archivo}. Pendientes: MongoDB y MySQL (requieren
 * la unidad de persistencia) y la publicación opcional del evento ErrorRegistrado.
 */
package ar.edu.utn.frba.ddsi.common.logging;
