package ar.edu.utn.ba.ddsi.smartlife.sales_service.services.impl;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.ItemVentaRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.events.PublicadorDeEventos;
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
 * Al final publica el evento <b>VentaRegistrada</b> en el broker (tópico "eventos", detalle
 * de la venta en JSON), para que otros servicios como el Trends Service reaccionen
 * (comunicación asincrónica).
 */
@Service
public class VentaServiceImpl implements VentaService {

	private final ComercioRepository comercioRepository;
	private final ProductoRepository productoRepository;
	private final VentaRepository ventaRepository;
	private final VentaMapper ventaMapper;
	private final PublicadorDeEventos publicadorDeEventos; // interfaz: RabbitMQ o log, según config

	public VentaServiceImpl(ComercioRepository comercioRepository,
					   ProductoRepository productoRepository,
					   VentaRepository ventaRepository,
					   VentaMapper ventaMapper,
					   PublicadorDeEventos publicadorDeEventos) {
		this.comercioRepository = comercioRepository;
		this.productoRepository = productoRepository;
		this.ventaRepository = ventaRepository;
		this.ventaMapper = ventaMapper;
		this.publicadorDeEventos = publicadorDeEventos;
	}

	@Override
	public VentaResponse create(VentaCreateRequest request) {
		// 1. Validar: el formato del DTO (comercio, al menos un item, cantidad > 0) ya lo validó
		//    Bean Validation en el controller. Acá quedan las reglas que dependen de los datos.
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

		// 4. Persistir ANTES de notificar: el repositorio le asigna el id, y así SFFA y SVIBAA
		//    reciben la venta con su número.
		ventaRepository.save(venta);

		// 5. Delegar en el dominio: el comercio registra la venta y notifica a sus observadores
		//    (patrón Observer: el service no sabe quiénes son los interesados).
		//    Si el dominio la rechaza (IllegalArgumentException), se deshace el guardado y se
		//    traduce a una excepción de negocio (400). Con una base de datos esto sería una
		//    transacción (@Transactional) que hace rollback sola.
		try {
			comercio.agregarVenta(venta);
		} catch (IllegalArgumentException ex) {
			ventaRepository.delete(venta);
			throw new BusinessException(ex.getMessage());
		}

		// 6. Publicar el evento VentaRegistrada con el detalle completo de la venta en JSON
		publicadorDeEventos.publicarVentaRegistrada(ventaMapper.toDetalle(venta));

		// 7. Mapear a DTO de salida (VentaMapper): los totales los calcula la Venta (dominio)
		return ventaMapper.toResponse(venta);
	}
}
