package ar.edu.utn.ba.ddsi.smartlife.trends_service.repositories;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto.Producto;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de productos (patrón Repository): el servicio habla con esta interfaz sin saber
 * dónde se guardan los datos. Hoy hay una implementación en memoria; mañana podría ser JPA/base de datos
 * sin modificar el servicio.
 */
public interface ProductoRepository {

	List<Producto> findAll();

	Optional<Producto> findById(Long id);

	Producto save(Producto producto);

	void delete(Producto producto);
}
