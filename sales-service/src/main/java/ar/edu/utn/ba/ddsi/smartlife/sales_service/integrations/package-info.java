/**
 * <h2>Integraciones con sistemas externos (adapters)</h2>
 *
 * Implementaciones de las interfaces que define el dominio para hablar con sistemas que no
 * son nuestros. Cada una es un <b>adapter</b>: traduce lo que necesita el dominio
 * ("informar esta venta") al protocolo del sistema externo (un SDK, una API REST, ...).
 *
 * <ul>
 *   <li>{@code sffa}: SFFA, integración mediante su SDK de Java.</li>
 *   <li>{@code svibaa}: SVIBAA, integración mediante su API REST.</li>
 * </ul>
 *
 * Son beans de Spring ({@code @Component}). El seeder los recibe inyectados y se los pasa a
 * los observadores al crearlos. Un error en un sistema externo <b>no debe hacer fallar la
 * venta</b>: los adapters lo registran en el log y siguen.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.integrations;
