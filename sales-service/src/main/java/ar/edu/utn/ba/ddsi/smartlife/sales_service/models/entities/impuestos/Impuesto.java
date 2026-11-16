package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;

/**
 * Interfaz común a todos los impuestos.
 *
 * Cada impuesto se calcula de una forma distinta, así que cada uno es una clase concreta que
 * implementa {@code calcular}. Un impuesto nuevo es una clase nueva, sin modificar las demás.
 * Se descartaron una única clase Impuesto con todos los cálculos (baja cohesión) y una clase
 * abstracta.
 */
public interface Impuesto {

	double calcular(Producto producto);

}
