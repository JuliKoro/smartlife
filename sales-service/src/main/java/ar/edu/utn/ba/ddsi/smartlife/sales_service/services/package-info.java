/**
 * <h2>Capa de servicios: orquestación de casos de uso</h2>
 *
 * Acá están las <b>interfaces</b> de los services: definen el contrato (las firmas)
 * de cada caso de uso. Las implementaciones concretas están en el subpaquete
 * {@code impl}.
 *
 * ¿Por qué una interfaz y una clase? Una interfaz sola no alcanza porque no tiene
 * comportamiento. Pero el controller conoce solo la interfaz, así que se puede
 * cambiar la clase concreta sin que el controller se entere ("estamos
 * disminuyendo el acoplamiento al mínimo posible").
 *
 * KISS y YAGNI: cada service tiene solo los métodos que piden sus casos de uso.
 * {@code ProductoService} tiene ABM + listado + precio porque el enunciado lo pide;
 * {@code VentaService} solo tiene {@code create}. "No hago cosas de más porque no
 * las voy a usar y nadie me las va a pagar."
 *
 * En otros proyectos a esta capa también se la llama <i>use cases</i>.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.services;
