package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.inmemory;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.ProductoRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.utils.GeneradorIdSecuencial;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación en memoria de ProductoRepository.
 *
 * {@code @Repository}: cuando Spring Boot ve esta anotación, instancia la clase y la inyecta
 * en cualquier constructor que pida un ProductoRepository (por ejemplo, ProductoServiceImpl).
 *
 * Los datos se guardan en una lista y se pierden al reiniciar la aplicación. "Acá haríamos el
 * cruce para ir a una base de datos", tema de la unidad de persistencia.
 */
@Repository
public class InMemoryProductoRepository implements ProductoRepository {

	// "Tabla" en memoria. En clase se usó un Map; cualquier colección sirve.
	private final List<Producto> productos = new ArrayList<>();
	// Como no hay base de datos que genere IDs, los asignamos a mano: 1, 2, 3...
	private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

	@Override
	public List<Producto> findAll() {
		// Devuelve una copia para que nadie modifique la lista interna desde afuera
		return new ArrayList<>(productos);
	}

	@Override
	public Optional<Producto> findById(Long id) {
		// findFirst() devuelve un Optional: vacío si no hay ningún producto con ese id
		return productos.stream().filter(p -> p.getId().equals(id)).findFirst();
	}

	@Override
	public List<Producto> findByComercioId(Long comercioId) {
		return productos.stream()
			.filter(p -> p.getComercio() != null && p.getComercio().getId() == comercioId)
			.toList();
	}

	@Override
	public Producto save(Producto producto) {
		if (producto.getId() == null) {
			// Alta: el producto todavía no tiene id, se lo generamos
			producto.setId(generadorId.siguiente());
			productos.add(producto);
			return producto;
		}
		// Modificación: se reemplaza la versión guardada por la nueva
		delete(producto);
		productos.add(producto);
		return producto;
	}

	@Override
	public void delete(Producto producto) {
		if (producto.getId() == null) {
			return;
		}
		productos.removeIf(p -> p.getId().equals(producto.getId()));
	}
}
