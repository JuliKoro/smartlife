package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos;

import lombok.AllArgsConstructor;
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
 * Lombok: {@code @Getter}/{@code @Setter} generan getters y setters, {@code @NoArgsConstructor}
 * un constructor vacío y {@code @AllArgsConstructor} uno con todos los atributos, que es el que
 * usa ProductoServiceImpl ({@code new Producto(null, tipo, precioBase, descripcion)}).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

	private Long id;
	private TipoProducto tipo;
	private double precioBase;
	private String descripcion;

	// Delega en el tipo de producto, que suma los impuestos que le corresponden
	public double totalImpuestos() {
		return this.tipo.totalImpuestos(this);
	}

	// Regla del enunciado: PrecioFinal = precioBase + suma(impuestos aplicados)
	public double precioFinal() {
		return this.precioBase + this.totalImpuestos();
	}

}
