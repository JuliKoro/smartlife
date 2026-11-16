package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de comercios.
 *
 * Como el comercio se modeló con lo mínimo (solo un id), no hay casos de uso que lo den de
 * alta: el comercio 1 lo carga el seeder (DataInitializer). Ver ProductoRepository para la
 * explicación general de por qué los repositorios son interfaces.
 */
public interface ComercioRepository {

	List<Comercio> findAll();

	Optional<Comercio> findById(Long id);

	Comercio save(Comercio comercio);

	void delete(Comercio comercio);
}
