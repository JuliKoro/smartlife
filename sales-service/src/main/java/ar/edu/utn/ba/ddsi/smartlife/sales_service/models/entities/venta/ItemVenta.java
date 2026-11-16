package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import lombok.Getter;

/**
 * Línea de una venta: un producto y la cantidad de unidades.
 *
 * Cada total multiplica el valor unitario del producto por la cantidad. El constructor valida
 * que la cantidad sea mayor a cero; si no, lanza IllegalArgumentException, que el
 * GlobalExceptionHandler traduce a 400.
 */
@Getter
public class ItemVenta {

	private final Producto producto;
	private final int cantidad;

	public ItemVenta(Producto producto, int cantidad) {
		if (cantidad <= 0) {
			throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
		}
		this.producto = producto;
		this.cantidad = cantidad;
	}

	public double subtotalPrecioBase() {
		return producto.getPrecioBase() * cantidad;
	}

	public double totalImpuestos() {
		return producto.totalImpuestos() * cantidad;
	}

	public double totalFinal() {
		return producto.precioFinal() * cantidad;
	}

}
