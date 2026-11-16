/**
 * <h2>Implementaciones concretas de los services</h2>
 *
 * Cada clase implementa una interfaz de {@code services} y está anotada con
 * {@code @Service}, para que Spring Boot la instancie (nunca hacemos {@code new}
 * de un service) y le inyecte sus dependencias por constructor.
 *
 * Receta típica de orquestación de un caso de uso:
 * <ol>
 *   <li><b>Validar</b> el DTO de entrada.</li>
 *   <li><b>Recuperar</b> del repositorio los objetos de dominio a partir de los IDs
 *       que llegaron ("me llegan los IDs; con estos IDs voy a buscarlos al
 *       repositorio y trabajo en objetos").</li>
 *   <li><b>Delegar</b> la lógica de negocio en el dominio.</li>
 *   <li><b>Persistir</b> a través del repositorio.</li>
 *   <li><b>Mapear</b> el resultado a un DTO de salida (con las clases de {@code mappers}).</li>
 * </ol>
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.services.impl;
