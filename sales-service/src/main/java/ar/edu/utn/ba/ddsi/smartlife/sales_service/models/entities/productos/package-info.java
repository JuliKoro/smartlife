/**
 * <h2>Productos y tipos de producto</h2>
 *
 * Decisión de diseño (alternativa 3): {@code Producto} es una clase concreta y
 * {@code TipoProducto} también. "Hogar" y "Electrónico" son <b>instancias</b> de
 * {@code TipoProducto}, no subclases.
 *
 * Alternativas descartadas:
 * <ul>
 *   <li>Clase abstracta Producto con subclases Hogar y Electrónico: baja cohesión
 *       y repetición de lógica si un tipo nuevo necesita EO y EI.</li>
 *   <li>Interfaz Producto con clases concretas: repite atributos y el cálculo del
 *       IVA en cada clase.</li>
 *   <li>TipoProducto como enum: hay que tocar código por cada tipo nuevo y no se
 *       le pueden asociar impuestos.</li>
 * </ul>
 *
 * Ventaja: para un tipo nuevo (por ejemplo jardinería) no se escribe código, solo
 * se crea otra instancia y se le asocian sus impuestos.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos;
