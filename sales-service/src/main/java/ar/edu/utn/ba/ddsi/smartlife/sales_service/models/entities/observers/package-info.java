/**
 * <h2>Interesados en las ventas (patrón Observer)</h2>
 *
 * Cuando se registra una venta hay que notificar a:
 * <ul>
 *   <li><b>SFFA</b> (Servicio de Facturación Ficticia Argentina): se integra con
 *       su SDK de Java.</li>
 *   <li><b>SVIBAA</b> (Servicio de Verificación de Impuestos Bien Aplicados): se
 *       integra con una API REST cuya interfaz todavía no se conoce.</li>
 * </ul>
 *
 * Decisión de diseño (alternativa 2): el comercio no conoce a cada interesado,
 * solo a la interfaz {@code ObservadorVenta}. Eso baja el acoplamiento y permite
 * agregar un interesado nuevo sin tocar {@code Comercio}.
 *
 * Pendiente: los dos observadores todavía son stubs (solo cuentan llamadas) y el
 * seeder no los registra en el comercio.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;
