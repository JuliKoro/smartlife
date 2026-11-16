package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import lombok.Getter;
import lombok.Setter;

/**
 * EO = 0.5 * precioBase + 4 * GananciasImpositivasEO (GananciasImpositivasEO = 4).
 * Se aplica a los productos Electrónicos. Los coeficientes son {@code static} con setter
 * porque pueden cambiar en el futuro.
 */
public class EO implements Impuesto {

	@Getter
	@Setter
	private static double factorPrecioBase = 0.5;

	@Getter
	@Setter
	private static double coeficienteGanancias = 4;

	@Getter
	@Setter
	private static double gananciasImpositivas = 4;

	@Override
	public double calcular(Producto producto) {
		return EO.factorPrecioBase * producto.getPrecioBase()
				+ EO.coeficienteGanancias * EO.gananciasImpositivas;
	}
}
