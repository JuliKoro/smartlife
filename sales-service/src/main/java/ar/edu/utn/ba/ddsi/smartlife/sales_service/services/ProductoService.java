package ar.edu.utn.ba.ddsi.smartlife.sales_service.services;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.PrecioProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoUpdateRequest;

import java.util.List;

/**
 * Contrato de los casos de uso de productos.
 *
 * Es una interfaz para que el controller dependa solo de estas firmas y no de la clase
 * concreta ({@code ProductoServiceImpl}). Si mañana hace falta otra implementación con
 * reglas distintas, se crea otra clase que implemente esta interfaz y el controller no cambia.
 *
 * Cada método sale del enunciado: "los comercios deben poder dar de alta (create),
 * modificar (update), eliminar (deleteById) y listar (findAll) todos los productos que
 * venden" y "consultar los precios finales" (getPrecio).
 * {@code findAll(comercioId)} filtra por comercio; con {@code null} devuelve todos.
 * Recibe y devuelve DTOs, nunca entidades de dominio.
 */
public interface ProductoService {

	List<ProductoResponse> findAll(Long comercioId);

	ProductoResponse findById(Long id);

	ProductoResponse create(ProductoCreateRequest request);

	ProductoResponse update(Long id, ProductoUpdateRequest request);

	void deleteById(Long id);

	PrecioProductoResponse getPrecio(Long id);
}
