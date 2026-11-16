package ar.edu.utn.ba.ddsi.smartlife.sales_service.services.impl;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.ItemVentaRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.BusinessException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ResourceNotFoundException;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.mappers.VentaMapper;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio.Comercio;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.ItemVenta;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.ComercioRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.ProductoRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories.VentaRepository;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.services.VentaService;
import org.springframework.stereotype.Service;

/**
 * Orquesta el caso de uso "Registrar ventas". En clase no se recorrió en detalle; el
 * docente pidió revisarlo como ejercicio. Sigue el mismo esquema que ProductoServiceImpl
 * ({@code @Service}, repositorios inyectados por constructor, DTOs de entrada y salida).
 *
 * Pendiente según el caso práctico: publicar el evento <b>VentaRegistrada</b> en el broker
 * (tópico "eventos", detalle de la venta en JSON) para que lo consuma el Trends Service.
 */
@Service
public class VentaServiceImpl implements VentaService {

	private final ComercioRepository comercioRepository;
	private final ProductoRepository productoRepository;
	private final VentaRepository ventaRepository;
	private final VentaMapper ventaMapper;

	public VentaServiceImpl(ComercioRepository comercioRepository,
					   ProductoRepository productoRepository,
					   VentaRepository ventaRepository,
					   VentaMapper ventaMapper) {
		this.comercioRepository = comercioRepository;
		this.productoRepository = productoRepository;
		this.ventaRepository = ventaRepository;
		this.ventaMapper = ventaMapper;
	}

	@Override
	public VentaResponse create(VentaCreateRequest request) {
		// 1. Validar el DTO (comercio, al menos un item, cada item con producto y cantidad > 0)
		validateRequest(request);
		// 2. Recuperar el comercio por ID (404 si no existe)
		Comercio comercio = comercioRepository.findById(request.comercioId())
			.orElseThrow(() -> new ResourceNotFoundException("No se encontró comercio con id " + request.comercioId()));

		// 3. Armar la venta en el dominio: un ItemVenta por cada item del request
		Venta venta = new Venta(null); // id null → lo asigna el repositorio
		for (ItemVentaRequest itemRequest : request.items()) {
			Producto producto = productoRepository.findById(itemRequest.productoId())
				.orElseThrow(() -> new ResourceNotFoundException("No se encontró producto con id " + itemRequest.productoId()));
			if (!comercio.vende(producto)) {
				throw new BusinessException("Todos los productos de la venta deben pertenecer al comercio indicado");
			}
			venta.agregarItem(new ItemVenta(producto, itemRequest.cantidad()));
		}

		// 4. Delegar en el dominio: el comercio registra la venta y notifica a sus observadores
		//    (patrón Observer: el service no sabe quiénes son los interesados).
		//    El dominio lanza IllegalArgumentException; acá se traduce a una excepción de negocio (400).
		try {
			comercio.agregarVenta(venta);
		} catch (IllegalArgumentException ex) {
			throw new BusinessException(ex.getMessage());
		}
		// 5. Persistir
		ventaRepository.save(venta);

		// 6. Mapear a DTO de salida (VentaMapper): los totales los calcula la Venta (dominio)
		return ventaMapper.toResponse(venta, comercio);
	}

	// Validaciones manuales del request; cualquier error → BusinessException → 400
	private void validateRequest(VentaCreateRequest request) {
		if (request == null) throw new BusinessException("El body de la venta es obligatorio");
		if (request.comercioId() == null) throw new BusinessException("El comercioId es obligatorio");
		if (request.items() == null || request.items().isEmpty()) throw new BusinessException("La venta debe incluir al menos un item");
		for (ItemVentaRequest item : request.items()) {
			if (item.productoId() == null) throw new BusinessException("Cada item debe incluir productoId");
			if (item.cantidad() <= 0) throw new BusinessException("La cantidad de cada item debe ser mayor a cero");
		}
	}
}
