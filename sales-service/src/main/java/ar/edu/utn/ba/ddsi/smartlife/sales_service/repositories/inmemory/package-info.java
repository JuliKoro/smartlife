/**
 * <h2>Repositorios en memoria</h2>
 *
 * Implementaciones anotadas con {@code @Repository}: Spring las instancia y las
 * inyecta donde se pida la interfaz correspondiente.
 *
 * Guardan todo en colecciones ({@code List}), así que los datos se pierden al
 * reiniciar. "En realidad acá haríamos el cruce para ir a una base de datos", que
 * se ve en la unidad de persistencia. En clase se mencionó un {@code Map}; da
 * igual la colección, lo importante es entender qué hace un repositorio.
 *
 * Como no hay base de datos que genere los IDs, se usa
 * {@code utils.GeneradorIdSecuencial}.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.inmemory;
