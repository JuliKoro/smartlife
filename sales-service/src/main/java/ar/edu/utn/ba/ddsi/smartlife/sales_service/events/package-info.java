/**
 * <h2>Eventos publicados en el broker de SmartLife</h2>
 *
 * Según el caso práctico (§2.3), SmartLife combina dos formas de comunicación:
 * <ul>
 *   <li><b>Sincrónica (REST):</b> cuando se necesita una respuesta inmediata. Ejemplo: registrar
 *       una venta (el que llama espera el resultado).</li>
 *   <li><b>Asincrónica (eventos):</b> cuando se busca desacoplamiento, no hace falta respuesta y
 *       varios servicios pueden reaccionar al mismo hecho. Los eventos se publican en un
 *       <b>broker de mensajería</b> común (RabbitMQ).</li>
 * </ul>
 *
 * El Sales Service publica <b>VentaRegistrada</b> en el tópico {@code eventos}, con el detalle
 * completo de la venta en JSON (§4.5). Lo consume, por ejemplo, el Trends Service. El Sales
 * Service no sabe quién lo consume: solo publica (publicación/suscripción).
 *
 * El service depende de la interfaz {@code PublicadorDeEventos}; hay dos implementaciones y se
 * elige una por configuración ({@code smartlife.broker.enabled}):
 * <ul>
 *   <li>{@code RabbitPublicadorDeEventos}: publica de verdad en RabbitMQ.</li>
 *   <li>{@code LogPublicadorDeEventos}: solo deja el evento en el log. Es la opción por
 *       defecto, para poder levantar el servicio y correr los tests sin un broker.</li>
 * </ul>
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;
