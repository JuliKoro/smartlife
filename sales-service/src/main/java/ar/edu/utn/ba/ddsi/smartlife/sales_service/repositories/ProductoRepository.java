package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de productos.
 *
 * Es una interfaz por el mismo motivo que los services: quien la usa (el service) no sabe
 * dónde se guardan los datos. Hoy la implementa InMemoryProductoRepository; mañana podría
 * ser una base de datos sin tocar el service.
 *
 * <ul>
 *   <li>{@code findById} devuelve un {@code Optional}: vacío si no lo encuentra. Eso permite
 *       encadenar {@code orElseThrow(...)} en el service.</li>
 *   <li>{@code save} sirve para alta (id null) y para modificación (id existente). En clase se
 *       mostró otra variante con {@code saveNew} / {@code saveExisting}; hay muchas formas de
 *       nombrarlos y con bases de datos aparecen sutilezas.</li>
 * </ul>
 */
public interface ProductoRepository {

	List<Producto> findAll();

	Optional<Producto> findById(Long id);

	// Productos que vende un comercio. Con una base de datos sería un "WHERE comercio_id = ?".
	List<Producto> findByComercioId(Long comercioId);

	Producto save(Producto producto);

	void delete(Producto producto);
}
