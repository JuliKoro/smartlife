/**
 * <h2>DTOs (Data Transfer Objects)</h2>
 *
 * "Todo lo que viene de afuera viene en un DTO. Todo lo que sale para afuera se va
 * en un DTO."
 *
 * ¿Para qué existen?
 * <ul>
 *   <li><b>Salida:</b> para elegir qué se devuelve al exterior. Ejemplo del docente:
 *       de un usuario nunca devolverías la contraseña.</li>
 *   <li><b>Entrada:</b> para pedir solo lo necesario. El ID del producto lo genera
 *       el sistema, así que no viene en el DTO de alta.</li>
 *   <li>Aunque se devuelva todo, conviene tenerlos igual: si mañana hay que sacar un
 *       campo de la API, se borra del DTO sin tocar el dominio.</li>
 * </ul>
 *
 * Convenciones:
 * <ul>
 *   <li>Entrada: sufijo {@code Request} (o {@code Input}). Salida: sufijo
 *       {@code Response} (o {@code Output}). Elegir una y no mezclar.</li>
 *   <li>Un DTO por cada interacción de entrada o salida.</li>
 *   <li>Subpaquetes por agregado ({@code producto}, {@code venta}, {@code error})
 *       "para que no sea una ensalada".</li>
 *   <li>Se escriben como {@code record}: objetos inmutables (value objects). Si no
 *       se entiende el record, un DTO puede ser una clase común con getters.</li>
 *   <li>Los DTOs de entrada declaran sus validaciones con <b>Bean Validation</b>
 *       ({@code @NotNull}, {@code @NotBlank}, {@code @Positive}, ...). El controller las
 *       dispara con {@code @Valid} y los services ya reciben datos con formato válido.</li>
 * </ul>
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos;
