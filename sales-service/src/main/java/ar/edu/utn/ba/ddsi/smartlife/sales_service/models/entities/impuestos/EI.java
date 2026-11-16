package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import lombok.Getter;
import lombok.Setter;

/**
 * EI = precioBase / 4 + 0.3 * GananciasImpositivasEI (GananciasImpositivasEI = 3.5).
 * Se aplica a los productos de Hogar. Los coeficientes son {@code static} con setter
 * porque pueden cambiar en el futuro.
 */
public class EI implements Impuesto {

	@Getter
	@Setter
	private static double divisorPrecioBase = 4;

	@Getter
	@Setter
	private static double factorGanancias = 0.3;

	@Getter
	@Setter
	private static double gananciasImpositivas = 3.5;

	@Override
	public double calcular(Producto producto) {
		return producto.getPrecioBase() / EI.divisorPrecioBase
				+ EI.factorGanancias * EI.gananciasImpositivas;
	}
}
