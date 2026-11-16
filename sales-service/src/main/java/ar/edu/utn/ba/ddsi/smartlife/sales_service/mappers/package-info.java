/**
 * <h2>Mappers: entidad de dominio → DTO</h2>
 *
 * Clases que solo transforman objetos de dominio en DTOs de salida. En clase el mapeo
 * estaba como método privado {@code toResponse} dentro del service; el docente comentó que
 * se podía sacar a una clase propia (por ejemplo {@code ProductoMapper}) "para que quede más
 * clean, más limpio mi service". Así cada clase tiene una sola responsabilidad (SRP):
 * el service orquesta y el mapper transforma.
 *
 * Están anotados con {@code @Component}, el estereotipo genérico de Spring: no son ni
 * services ni repositorios, pero igual queremos que Spring los instancie y los inyecte.
 *
 * El mapeo se hace "a mano". Existen librerías como MapStruct que lo generan, pero a veces
 * hay campos calculados que igual hay que completar a mano (por ejemplo, los totales).
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers;
