/**
 * <h2>Capa de dominio</h2>
 *
 * Las entidades modeladas en la Clase 03: es "capa de dominio pura". Acá viven las
 * reglas de negocio; los services solo las orquestan.
 *
 * Esta capa no conoce nada de Spring, HTTP, JSON ni repositorios. Por eso se puede
 * probar sola con tests unitarios (ver {@code DominioSalesServiceTest}).
 *
 * Ver "SmartLife - Decisiones de Diseño" para las alternativas que se evaluaron
 * en cada caso.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities;
