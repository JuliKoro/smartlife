package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos.Impuesto;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tipo o categoría de producto y los impuestos que se le aplican.
 *
 * "Hogar" y "Electrónico" son <b>instancias</b> de esta clase (las crea el seeder):
 * <ul>
 *   <li>Hogar → IVA + EI</li>
 *   <li>Electrónico → IVA + EO</li>
 * </ul>
 * Para un tipo nuevo (por ejemplo jardinería) no hay que escribir código: alcanza con crear
 * otra instancia y asociarle sus impuestos, incluso en tiempo de ejecución. Es más flexible que
 * subclases o un enum, que obligan a tocar código por cada tipo nuevo.
 *
 * El {@code id} se agregó en la Clase 04 para poder guardarlo en un repositorio y referenciarlo
 * desde los DTOs ({@code tipoProductoId}).
 */
@Getter
public class TipoProducto {
	@Setter
	private Long id;
	@Setter
	private String descripcion;
	private final List<Impuesto> impuestos;

	public TipoProducto(String descripcion) {
		this(null, descripcion);
	}

	public TipoProducto(Long id, String descripcion) {
		this.id = id;
		this.descripcion = descripcion;
		this.impuestos = new ArrayList<>();
	}

	public void agregarImpuestos(Impuesto... impuestosNuevos) {
		Collections.addAll(this.impuestos, impuestosNuevos);
	}

	public double totalImpuestos(Producto producto) {
		return this.impuestos.stream().mapToDouble(i -> i.calcular(producto)).sum();
	}
}
