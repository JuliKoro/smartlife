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
 * Cada observador delega la comunicación con el sistema externo en un <b>adapter</b>
 * ({@code SffaAdapter}, {@code SvibaaAdapter}). Las interfaces de los adapters las define el
 * dominio y las implementaciones están en el paquete {@code integrations}. El seeder registra
 * los dos observadores en el comercio.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers;
