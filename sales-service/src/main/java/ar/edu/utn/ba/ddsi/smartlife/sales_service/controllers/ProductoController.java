package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.api.ApiResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.PrecioProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoUpdateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.services.ProductoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Expone los endpoints de los casos de uso "Gestionar productos" y
 * "Consultar precio de productos".
 *
 * <ul>
 *   <li>{@code @RestController}: le dice a Spring Boot que esta clase es un controller
 *       de tipo REST y que tiene que instanciarla. Además, todo lo que devuelvan sus
 *       métodos se serializa automáticamente a JSON en el body de la respuesta HTTP.</li>
 *   <li>{@code @RequestMapping}: define la ruta "padre". Todos los endpoints de esta
 *       clase empiezan con {@code /sales-service/productos}. Sin esto habría que repetir
 *       la ruta completa en cada método.</li>
 * </ul>
 *
 * Códigos de estado: si no se indica nada, una respuesta exitosa es 200 OK. Los
 * errores (404, 400, ...) no se manejan acá sino en el GlobalExceptionHandler.
 *
 * Todas las respuestas usan el formato estándar {@link ApiResponse}: el DTO va dentro de
 * {@code data} ({@code ApiResponse.ok(dto)}). La excepción es el DELETE: con 204 No Content
 * la respuesta no tiene body.
 *
 * <b>Logging:</b> {@code @Slf4j} (Lombok) genera un atributo {@code log} (SLF4J, que en Spring
 * Boot escribe con Logback). Cada endpoint registra la request que llegó, como sugirió el
 * docente: "podrían loguear acá en el controller que llegó una request" para ir viendo qué
 * pasa. Se usan placeholders {@code {}} en vez de concatenar strings: el mensaje solo se arma
 * si ese nivel de log está activo.
 */
@Slf4j
@RestController
@RequestMapping("/sales-service/productos")
public class ProductoController {

	// El controller conoce la INTERFAZ del service, no la clase concreta.
	// En tiempo de ejecución Spring le inyecta la implementación (ProductoServiceImpl).
	private final ProductoService productoService;

	// Inyección de dependencias por constructor: este constructor lo llama Spring, no nosotros.
	// Debe haber una sola implementación de ProductoService anotada como bean; si hubiera
	// varias, Spring no sabría cuál elegir (se resuelve con "profiles", tema más avanzado).
	public ProductoController(ProductoService productoService) {
		this.productoService = productoService;
	}

	/**
	 * GET /sales-service/productos → listar todos los productos (200 OK).
	 * GET /sales-service/productos?comercioId=1 → solo los productos que vende el comercio 1.
	 * {@code @GetMapping} sin ruta: toma la del {@code @RequestMapping} de la clase.
	 * {@code @RequestParam}: lee un <b>query param</b> (lo que va después del "?"), a diferencia
	 * de {@code @PathVariable}, que lee una parte de la ruta. {@code required = false} lo hace opcional.
	 * Spring convierte la List de DTOs en un array JSON.
	 */
	@GetMapping
	public ApiResponse<List<ProductoResponse>> getAll(@RequestParam(required = false) Long comercioId) {
		log.info("GET /sales-service/productos comercioId={}", comercioId);
		return ApiResponse.ok(productoService.findAll(comercioId)); // "le patea la pelota al service"
	}

	/**
	 * GET /sales-service/productos/{id} → consultar un producto. Ejemplo: /sales-service/productos/1
	 * {@code @PathVariable}: toma el pedazo variable {id} de la ruta y lo pasa como parámetro.
	 * Matchea por nombre; si el parámetro se llamara distinto: {@code @PathVariable("id") Long identificador}.
	 * Si no existe, el service lanza ResourceNotFoundException → 404.
	 */
	@GetMapping("/{id}")
	public ApiResponse<ProductoResponse> getById(@PathVariable Long id) {
		log.info("GET /sales-service/productos/{}", id);
		return ApiResponse.ok(productoService.findById(id));
	}

	/**
	 * POST /sales-service/productos → alta de producto.
	 * {@code @RequestBody}: Spring deserializa el JSON del body a una instancia del DTO.
	 * Los nombres de los campos del JSON tienen que coincidir con los del record.
	 * {@code @Valid}: dispara las validaciones declaradas en el DTO (Bean Validation). Si alguna
	 * falla, el método ni se ejecuta y se responde 400 con el detalle de los campos inválidos.
	 * {@code @ResponseStatus(CREATED)}: si todo sale bien responde 201 en vez de 200.
	 */
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ApiResponse<ProductoResponse> create(@Valid @RequestBody ProductoCreateRequest request) {
		log.info("POST /sales-service/productos body={}", request); // los records traen toString()
		return ApiResponse.ok(productoService.create(request));
	}

	/**
	 * PUT /sales-service/productos/{id} → modificar un producto.
	 * La API sugerida del caso práctico (§4.5) proponía {@code PUT /sales-service/productos} con el
	 * id en el body; se cambió siguiendo la observación del docente: por convención REST, el id
	 * del recurso va en la ruta y el body solo trae los datos nuevos.
	 */
	@PutMapping("/{id}")
	public ApiResponse<ProductoResponse> update(@PathVariable Long id, @Valid @RequestBody ProductoUpdateRequest request) {
		log.info("PUT /sales-service/productos/{} body={}", id, request);
		return ApiResponse.ok(productoService.update(id, request));
	}

	/**
	 * DELETE /sales-service/productos/{id} → eliminar un producto.
	 * Responde 204 No Content porque no hay nada que devolver en el body.
	 * No figura en la API sugerida, pero lo pide el CU "Gestionar productos".
	 */
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		log.info("DELETE /sales-service/productos/{}", id);
		productoService.deleteById(id);
	}

	/**
	 * GET /sales-service/productos/{id}/precio → precio base, total de impuestos y precio final.
	 * Devuelve un DTO específico que solo tiene lo relacionado con el precio.
	 */
	@GetMapping("/{id}/precio")
	public ApiResponse<PrecioProductoResponse> getPrecio(@PathVariable Long id) {
		log.info("GET /sales-service/productos/{}/precio", id);
		return ApiResponse.ok(productoService.getPrecio(id));
	}
}
