/**
 * <h2>Manejo global de errores</h2>
 *
 * Contiene el {@code GlobalExceptionHandler}, anotado con
 * {@code @RestControllerAdvice}. Atrapa las excepciones que se lanzan en cualquier
 * capa y las convierte en una respuesta HTTP con el código de estado correcto
 * (404, 400, 409) en vez de un 500.
 *
 * "Si esto no estuviera, nuestro servidor devolvería un 500 cada vez que hubiera
 * una excepción."
 *
 * Los errores inesperados (500) se registran con el Logging SDK de common-lib.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers.advice;
