package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.TipoProducto;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de tipos de producto ("Hogar", "Electrónico", ...).
 *
 * Como los tipos de producto son instancias y no subclases, se pueden guardar y recuperar
 * como cualquier otro objeto. Un tipo nuevo se agrega con una instancia más, sin escribir código.
 * Hoy los carga el seeder (DataInitializer).
 */
public interface TipoProductoRepository {

	List<TipoProducto> findAll();

	Optional<TipoProducto> findById(Long id);

	TipoProducto save(TipoProducto tipoProducto);

	void delete(TipoProducto tipoProducto);
}
