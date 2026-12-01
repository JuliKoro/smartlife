package ar.edu.utn.ba.ddsi.smartlife.trends_service.services.impl;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.evento.VentaRegistradaEvento;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.producto.ProductoFeedbackResponse;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.producto.ProductoTrendResponse;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.exceptions.BusinessException;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.exceptions.ResourceNotFoundException;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto.Producto;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.repositories.ComercioRepository;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.repositories.ProductoRepository;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.services.TrendProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación de los casos de uso: acá está la ORQUESTACIÓN (Clase 06).
 * <p>
 * Patrón repetido en todos los casos de uso que modifican estado:
 * </p>
 * <ol>
 * <li>Obtener el producto del repositorio (404 si no existe).</li>
 * <li>Delegar al dominio: {@code producto.recibirLike()}, {@code registrarVenta(..)}, etc. Ahí el producto
 * le avisa a su {@code EstadoTendencia} (patrón State) y éste decide si hay que cambiar de estado.</li>
 * <li>Guardar con el repositorio.</li>
 * <li>Mapear la entidad a un DTO de respuesta (no se expone el dominio hacia afuera).</li>
 * </ol>
 * <p>
 * Idea de la clase: el servicio NO tiene {@code if} sobre el nivel de tendencia; esa decisión está cosificada en
 * las clases de estado (polimorfismo en lugar de condicionales).
 * </p>
 * {@code @Service} registra la clase como bean de Spring (capa de negocio).
 */
@Service
public class TrendProductoServiceImpl implements TrendProductoService {

	// Dependencias como interfaces: hoy hay repos en memoria; mañana podrían ser JPA sin tocar este servicio.
	private final ProductoRepository productoRepository;
	private final ComercioRepository comercioRepository;

	public TrendProductoServiceImpl(ProductoRepository productoRepository, ComercioRepository comercioRepository) {
		this.productoRepository = productoRepository;
		this.comercioRepository = comercioRepository;
	}

    @Override
    public ProductoTrendResponse buscarPorId(Long idProducto) {
        Producto producto = obtenerProducto(idProducto);
        return mapear(producto);
    }

    @Override
    public List<ProductoTrendResponse> buscarTodos() {
        return productoRepository.findAll().stream()
            .map(this::mapear)
            .collect(Collectors.toList());
    }

	@Override
	// CU Registrar like: buscar -> dominio (suma el like y el estado evalúa si cambia) -> guardar -> DTO.
	public ProductoFeedbackResponse registrarLike(Long productoId) {
		Producto producto = obtenerProducto(productoId);
		producto.recibirLike();
		productoRepository.save(producto);
		return mapearFeedback(producto);
	}

	@Override
	public ProductoFeedbackResponse registrarDislike(Long productoId) {
		Producto producto = obtenerProducto(productoId);
		producto.recibirDislike();
		productoRepository.save(producto);
		return mapearFeedback(producto);
	}

	@Override
	// CU Procesar VentaRegistrada. La validación de la entrada es del servicio (BusinessException -> 400);
	// las reglas de tendencia las resuelve el dominio.
	public void procesarVentaRegistrada(VentaRegistradaEvento evento) {
		if (evento.cantidadVendida() <= 0) {
			throw new BusinessException("La cantidad vendida debe ser mayor a cero");
		}
		Producto producto = obtenerProducto(evento.productoId());
		// El producto acumula la venta, actualiza fechaUltimaVenta y delega en su estado actual (nuevaVentaDe).
		// Acá puede ocurrir la transición Normal -> EnAuge -> EnTendencia.
		producto.registrarVenta(evento.cantidadVendida());
		productoRepository.save(producto);
	}

	// Mapeo entidad -> DTO. El campo 'detalle' sale de producto.detalle(), que ejecuta el Template Method
	// de EstadoTendencia (ícono + leyenda según el estado actual).
	private ProductoTrendResponse mapear(Producto producto) {
		productoRepository.save(producto);
		return new ProductoTrendResponse(
                producto.getId(),
                producto.detalle(),
                producto.getLikes(),
                producto.getDislikes(),
                producto.getVentasAcumuladas()
		);
	}

	private ProductoFeedbackResponse mapearFeedback(Producto producto) {
		return new ProductoFeedbackResponse(
			producto.getId(),
			producto.getLikes(),
			producto.getDislikes()
		);
	}

	// Método de apoyo que centraliza el 'buscar o 404' y evita repetir el orElseThrow en cada caso de uso.
	// Optional obliga a manejar explícitamente el caso 'no existe'.
	private Producto obtenerProducto(Long productoId) {
		return productoRepository.findById(productoId)
			.orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
	}
}
