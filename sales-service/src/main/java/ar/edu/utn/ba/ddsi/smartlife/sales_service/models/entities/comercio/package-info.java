/**
 * <h2>Comercio</h2>
 *
 * Decisión de diseño: se modela <b>lo mínimo necesario</b>, que es un {@code id}.
 * Puede que los comercios estén gestionados por otro servicio que no está
 * especificado en el enunciado, y ese id serviría para identificarlo allá.
 *
 * Por eso no hay ABM de comercios: el comercio 1 lo crea el seeder y los requests
 * solo lo referencian por {@code comercioId}.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio;
