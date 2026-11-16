package ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.PrecioProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import org.springframework.stereotype.Component;

/**
 * Transforma un {@link Producto} en los DTOs de salida del CU "Gestionar productos" y
 * "Consultar precio de productos".
 *
 * Nunca se devuelve la entidad al exterior: acá se elige qué datos se exponen. Por ejemplo,
 * del TipoProducto solo salen su id y su descripción, no la lista de impuestos.
 */
@Component
public class ProductoMapper {

	public ProductoResponse toResponse(Producto producto) {
		return new ProductoResponse(
			producto.getId(),
			producto.getComercio().getId(), // el producto conoce a su comercio
			producto.getTipo().getId(),
			producto.getTipo().getDescripcion(),
			producto.getPrecioBase(),
			producto.getDescripcion()
		);
	}

	// Los valores calculados (impuestos y precio final) se los pide al dominio: el mapper no calcula
	public PrecioProductoResponse toPrecioResponse(Producto producto) {
		return new PrecioProductoResponse(
			producto.getId(),
			producto.getPrecioBase(),
			producto.totalImpuestos(),
			producto.precioFinal()
		);
	}
}
