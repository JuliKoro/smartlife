/**
 * <h2>Configuración de Spring</h2>
 *
 * <ul>
 *   <li>{@code DataInitializer}: seeder que carga datos de prueba al levantar la aplicación
 *       (tipos de producto Hogar y Electrónico y un comercio). Hace falta porque la
 *       persistencia es en memoria: sin él, todo arrancaría vacío.</li>
 *   <li>{@code BrokerConfig}: exchange "eventos" y conversor JSON de RabbitMQ.</li>
 *   <li>{@code LoggingSdkConfig}: expone el Logger del Logging SDK como bean.</li>
 * </ul>
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.config;
