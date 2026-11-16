/**
 * <h2>Capa de presentación: controllers REST</h2>
 *
 * Acá van las clases controladoras. Responsabilidad (según el docente): el
 * controller "es con quien interactúa el usuario", define los <b>endpoints</b> y
 * <b>no tiene lógica de negocio</b>: solo "le patea la pelota al service" y
 * devuelve lo que este le da.
 *
 * Puntos clave:
 * <ul>
 *   <li>Cada controller conoce la <b>interfaz</b> del service, nunca la clase
 *       concreta ({@code ProductoService}, no {@code ProductoServiceImpl}).</li>
 *   <li>Recibe y devuelve <b>DTOs</b>, nunca entidades de dominio.</li>
 *   <li>No convierte nada a JSON a mano: al ser {@code @RestController}, Spring
 *       deserializa el body a DTO y serializa la respuesta a JSON ("magia" de
 *       Spring Boot).</li>
 *   <li>No tiene try/catch: los errores los traduce el
 *       {@code advice.GlobalExceptionHandler}.</li>
 * </ul>
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers;
