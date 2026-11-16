package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistencia de ventas. Ver ProductoRepository para la explicación general.
 */
public interface VentaRepository {

	List<Venta> findAll();

	Optional<Venta> findById(Long id);

	Venta save(Venta venta);

	void delete(Venta venta);
}
