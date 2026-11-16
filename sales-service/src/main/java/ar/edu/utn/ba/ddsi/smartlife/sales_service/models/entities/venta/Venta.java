package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Venta registrada por un comercio. Puede involucrar uno o varios productos, cada uno en un
 * {@link ItemVenta}.
 *
 * Los totales se calculan sumando los de cada item. En la Clase 04 el id pasó de {@code long}
 * final a {@code Long} con setter: la venta se crea con id null y el repositorio se lo asigna
 * al guardarla.
 *
 * La venta guarda la referencia al {@link Comercio} que la registró (la asigna
 * {@code Comercio.agregarVenta}). Así los observadores y el evento VentaRegistrada pueden
 * informar de qué comercio es la venta sin recibir parámetros extra.
 */
@Getter
public class Venta {

	@Setter
	private Long id;
	private LocalDate fechaRegistro;
	private List<ItemVenta> items;
	@Setter
	private Comercio comercio;

	public Venta(Long id) {
		this.id = id;
		this.fechaRegistro = LocalDate.now();
		this.items = new ArrayList<>();
	}

	public void agregarItem(ItemVenta... items) {
		Collections.addAll(this.items, items);
	}

	public double totalPrecioBase() {
		return this.items.stream().mapToDouble(ItemVenta::subtotalPrecioBase).sum();
	}

	public double totalImpuestos() {
		return this.items.stream().mapToDouble(ItemVenta::totalImpuestos).sum();
	}

	public double totalFinal() {
		return this.items.stream().mapToDouble(ItemVenta::totalFinal).sum();
	}
}
