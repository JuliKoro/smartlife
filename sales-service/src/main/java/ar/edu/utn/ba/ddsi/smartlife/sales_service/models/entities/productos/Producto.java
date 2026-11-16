package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Producto que vende un comercio.
 *
 * Decisión de diseño (alternativa 3): clase concreta con id, precio base y descripción. El
 * tipo ("Hogar", "Electrónico") es una instancia de {@link TipoProducto}, no una subclase.
 *
 * El producto no sabe calcular impuestos ("¿realmente es responsabilidad del producto saber
 * calcular los impuestos?"): delega en su tipo, que conoce qué impuestos se le aplican.
 *
 * El producto guarda la referencia al {@link Comercio} que lo vende. Antes, para saber de
 * quién era un producto había que recorrer todos los comercios; con la referencia alcanza con
 * {@code producto.getComercio()} (y con persistencia real sería una relación muchos a uno).
 * La referencia la mantiene {@code Comercio.agregarProducto} / {@code Comercio.quitarProducto},
 * para que las dos puntas de la relación siempre estén sincronizadas.
 *
 * Lombok: {@code @Getter}/{@code @Setter} generan getters y setters y {@code @NoArgsConstructor}
 * un constructor vacío. El constructor con datos se escribe a mano porque el comercio no se
 * pasa al crear el producto: lo asigna el comercio al agregarlo.
 */
@Getter
@Setter
@NoArgsConstructor
public class Producto {

	private Long id;
	private TipoProducto tipo;
	private double precioBase;
	private String descripcion;
	private Comercio comercio; // comercio que vende este producto

	public Producto(Long id, TipoProducto tipo, double precioBase, String descripcion) {
		this.id = id;
		this.tipo = tipo;
		this.precioBase = precioBase;
		this.descripcion = descripcion;
	}

	// Delega en el tipo de producto, que suma los impuestos que le corresponden
	public double totalImpuestos() {
		return this.tipo.totalImpuestos(this);
	}

	// Regla del enunciado: PrecioFinal = precioBase + suma(impuestos aplicados)
	public double precioFinal() {
		return this.precioBase + this.totalImpuestos();
	}

}
