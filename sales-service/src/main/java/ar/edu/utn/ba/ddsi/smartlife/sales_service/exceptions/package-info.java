/**
 * <h2>Excepciones propias (custom)</h2>
 *
 * Todas heredan de {@link RuntimeException}, es decir, son <b>no chequeadas</b>:
 * no obligan a usar try/catch ni a declararlas con {@code throws}. (Las que heredan
 * de {@link Exception} son <b>chequeadas</b> y el IDE obliga a manejarlas.)
 *
 * Tener excepciones propias permite capturar casos particulares y devolver códigos
 * de estado particulares. Se lanzan en los services y las traduce el
 * {@code controllers.advice.GlobalExceptionHandler}:
 * <ul>
 *   <li>{@code ResourceNotFoundException} → 404 Not Found</li>
 *   <li>{@code BusinessException} → 400 Bad Request</li>
 *   <li>{@code ConflictException} → 409 Conflict</li>
 * </ul>
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions;
