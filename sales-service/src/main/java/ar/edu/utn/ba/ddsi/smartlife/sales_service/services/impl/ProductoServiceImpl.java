package ar.edu.utn.ba.ddsi.smartlife.sales_service.services.impl;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.PrecioProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.producto.ProductoUpdateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.BusinessException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ResourceNotFoundException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.TipoProducto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.ComercioRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.ProductoRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.TipoProductoRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.services.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de productos: valida, busca en los repositorios, delega en el
 * dominio, persiste y transforma el resultado en DTOs.
 *
 * {@code @Service}: le dice a Spring Boot "esta clase es un service y tenés que encargarte
 * vos de instanciarla". Nunca hacemos {@code new ProductoServiceImpl(...)}: lo hace el
 * framework. Spring no necesita ninguna dependencia extra para esto; a todas estas clases
 * que gestiona se las llama <b>beans</b> (componentes estereotipados).
 */
@Service
public class ProductoServiceImpl implements ProductoService {

	// Dependencias del service: tres repositorios, tipados por su INTERFAZ.
	// El service no sabe que hoy son repos en memoria; si mañana es una base de datos, no cambia.
	// "final" → el atributo es inmutable, no cambia durante la ejecución.
	private final ProductoRepository productoRepository;
	private final ComercioRepository comercioRepository;
	private final TipoProductoRepository tipoProductoRepository;

	// INYECCIÓN DE DEPENDENCIAS por constructor: ¿quién le pasa estos parámetros? El framework.
	// Spring busca el bean que implementa cada interfaz (InMemory*Repository) y lo inyecta.
	public ProductoServiceImpl(ProductoRepository productoRepository,
						   ComercioRepository comercioRepository,
						   TipoProductoRepository tipoProductoRepository) {
		this.productoRepository = productoRepository;
		this.comercioRepository = comercioRepository;
		this.tipoProductoRepository = tipoProductoRepository;
	}

	/**
	 * Listar productos. El repo devuelve {@code List<Producto>} (dominio), pero hacia el
	 * controller nunca salen entidades: con {@code map} se transforma cada una en un DTO.
	 * {@code this::toResponse} es una <b>referencia a método</b>, equivalente a la lambda
	 * {@code producto -> this.toResponse(producto)}. Solo se puede usar cuando el parámetro
	 * de la lambda es exactamente el que se le pasa al método.
	 */
	@Override
	public List<ProductoResponse> findAll() {
		return productoRepository.findAll().stream().map(this::toResponse).toList();
	}

	/**
	 * Buscar por ID. Si el producto no existe, getProductoOrThrow lanza la excepción y la
	 * ejecución se corta ahí (termina en un 404). Si existe, se mapea a DTO y sale.
	 */
	@Override
	public ProductoResponse findById(Long id) {
		return toResponse(getProductoOrThrow(id));
	}

	/**
	 * Alta de producto. Ejemplo de la receta de orquestación de un caso de uso.
	 */
	@Override
	public ProductoResponse create(ProductoCreateRequest request) {
		// 1. Validar el DTO de entrada antes de crear nada
		validateCreateRequest(request);
		// 2. Recuperar los objetos de dominio a partir de los IDs que llegaron en el request
		Comercio comercio = getComercioOrThrow(request.comercioId());
		TipoProducto tipo = getTipoOrThrow(request.tipoProductoId()); // "Hogar" o "Electrónico" son instancias
		// id = null: el ID lo genera el repositorio al guardar. Se usa el @AllArgsConstructor de Lombok.
		Producto producto = new Producto(null, tipo, request.precioBase(), request.descripcion().trim());
		// 3. Delegar en el dominio: asociar el producto al comercio (antes de guardar)
		comercio.agregarProducto(producto);
		// 4. Persistir
		productoRepository.save(producto);
		// 5. Mapear a DTO de salida. No es obligatorio devolver todo: podría ser solo el id o un booleano.
		return toResponse(producto, comercio);
	}

	/**
	 * Modificar un producto. Además de validar, chequea una regla de negocio: el producto
	 * tiene que pertenecer al comercio indicado.
	 */
	@Override
	public ProductoResponse update(ProductoUpdateRequest request) {
		validateUpdateRequest(request);
		Producto producto = getProductoOrThrow(request.id());
		Comercio comercio = getComercioOrThrow(request.comercioId());
		TipoProducto tipo = getTipoOrThrow(request.tipoProductoId());

		if (!comercio.getProductos().contains(producto)) {
			throw new BusinessException("El producto no pertenece al comercio indicado");
		}

		producto.setTipo(tipo);
		producto.setPrecioBase(request.precioBase());
		producto.setDescripcion(request.descripcion().trim());
		productoRepository.save(producto); // save con id existente = actualización
		return toResponse(producto, comercio);
	}

	/**
	 * Eliminar un producto: se lo desasocia de su comercio y se lo borra del repositorio.
	 */
	@Override
	public void deleteById(Long id) {
		Producto producto = getProductoOrThrow(id);
		Comercio comercio = findComercioOwner(producto);
		comercio.getProductos().remove(producto);
		productoRepository.delete(producto);
	}

	/**
	 * Consultar precio. Mejor ejemplo de orquestación: el service NO calcula impuestos.
	 * Le pregunta al Producto, que delega en su TipoProducto, que suma cada Impuesto.
	 * Devuelve un DTO específico con lo relacionado al precio.
	 */
	@Override
	public PrecioProductoResponse getPrecio(Long id) {
		Producto producto = getProductoOrThrow(id);
		return new PrecioProductoResponse(producto.getId(), producto.getPrecioBase(), producto.totalImpuestos(), producto.precioFinal());
	}

	// ---------------------------------------------------------------------------------
	// MAPPERS: transforman entidades de dominio en DTOs.
	// Se podrían sacar a una clase propia (por ejemplo ProductoMapper) para que el service
	// quede más limpio, o generarse con librerías como MapStruct.
	// ---------------------------------------------------------------------------------

	private ProductoResponse toResponse(Producto producto) {
		Comercio comercio = findComercioOwner(producto);
		return toResponse(producto, comercio);
	}

	private ProductoResponse toResponse(Producto producto, Comercio comercio) {
		return new ProductoResponse(
			producto.getId(),
			comercio.getId(),
			producto.getTipo().getId(),
			producto.getTipo().getDescripcion(),
			producto.getPrecioBase(),
			producto.getDescripcion()
		);
	}

	// Busca a qué comercio pertenece un producto recorriendo TODOS los comercios.
	// Funciona con pocos datos en memoria; con persistencia real se resolvería con una consulta.
	private Comercio findComercioOwner(Producto producto) {
		return comercioRepository.findAll().stream()
			.filter(c -> c.getProductos().contains(producto))
			.findFirst()
			.orElseThrow(() -> new ResourceNotFoundException("No se encontró comercio para el producto " + producto.getId()));
	}

	// ---------------------------------------------------------------------------------
	// VALIDACIONES: hechas "a mano" en el service. Si algo falla se lanza BusinessException,
	// que el GlobalExceptionHandler traduce a 400. También se podrían delegar en el DTO con
	// Bean Validation (@NotNull, @Positive + @Valid), pero en clase se evitó sumar más "magia".
	// ---------------------------------------------------------------------------------

	private void validateCreateRequest(ProductoCreateRequest request) {
		if (request == null) throw new BusinessException("El body del producto es obligatorio");
		if (request.comercioId() == null) throw new BusinessException("El comercioId es obligatorio");
		if (request.tipoProductoId() == null) throw new BusinessException("El tipoProductoId es obligatorio");
		validateCommonFields(request.precioBase(), request.descripcion());
	}

	private void validateUpdateRequest(ProductoUpdateRequest request) {
		if (request == null) throw new BusinessException("El body del producto es obligatorio");
		if (request.id() == null) throw new BusinessException("El id del producto es obligatorio");
		if (request.comercioId() == null) throw new BusinessException("El comercioId es obligatorio");
		if (request.tipoProductoId() == null) throw new BusinessException("El tipoProductoId es obligatorio");
		validateCommonFields(request.precioBase(), request.descripcion());
	}

	// Validaciones compartidas entre alta y modificación
	private void validateCommonFields(double precioBase, String descripcion) {
		if (descripcion == null || descripcion.isBlank()) throw new BusinessException("La descripcion del producto es obligatoria");
		if (precioBase <= 0) throw new BusinessException("El precio base debe ser mayor a cero");
	}

	// ---------------------------------------------------------------------------------
	// BÚSQUEDAS "OR THROW": el repo devuelve un Optional (puede venir vacío).
	// orElseThrow: "si no hay nada, lanzá esta excepción". ResourceNotFoundException → 404.
	// ---------------------------------------------------------------------------------

	private Comercio getComercioOrThrow(Long comercioId) {
		return comercioRepository.findById(comercioId)
			.orElseThrow(() -> new ResourceNotFoundException("No se encontró comercio con id " + comercioId));
	}

	private Producto getProductoOrThrow(Long productoId) {
		return productoRepository.findById(productoId)
			.orElseThrow(() -> new ResourceNotFoundException("No se encontró producto con id " + productoId));
	}

	private TipoProducto getTipoOrThrow(Long tipoProductoId) {
		return tipoProductoRepository.findById(tipoProductoId)
			.orElseThrow(() -> new ResourceNotFoundException("No se encontró tipo de producto con id " + tipoProductoId));
	}
}
