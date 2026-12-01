package ar.edu.utn.ba.ddsi.smartlife.trends_service.controllers;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.evento.VentaRegistradaEvento;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.producto.ProductoFeedbackResponse;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.dtos.producto.ProductoTrendResponse;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.services.TrendProductoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Capa de entrada HTTP del Trends Service (Clase 06).
 * <p>
 * Es <b>solo</b> un adaptador: recibe el request, delega en el servicio y devuelve el resultado. No tiene reglas de
 * negocio (esas viven en el dominio: {@code Producto} y los estados de tendencia) ni orquesta nada: la orquestación
 * del caso de uso es del {@link TrendProductoService}.
 * </p>
 * <ul>
 * <li>{@code @RestController} = {@code @Controller} + {@code @ResponseBody}: lo que devuelve cada método con
 * {@code return} se serializa a JSON y es el <i>body de la response</i>.</li>
 * <li>{@code @RequestMapping} define el prefijo común de todas las rutas (con el nombre del servicio, para poder
 * enrutar desde el API Gateway).</li>
 * <li>Request = lo que llega del cliente (parámetros del método); Response = lo que contestamos (el {@code return}).
 * Eso es independiente del verbo HTTP.</li>
 * </ul>
 */
@RestController
@RequestMapping("/trends-service/trends/productos")
public class TrendsProductoController {

	// Se depende de la INTERFAZ del servicio, no de su implementación (DIP).
	private final TrendProductoService trendProductoService;

	// Inyección de dependencias por constructor: Spring busca el bean que implemente TrendProductoService
	// (TrendProductoServiceImpl, anotado con @Service) y lo pasa acá. No hace falta @Autowired.
	public TrendsProductoController(TrendProductoService trendProductoService) {
		this.trendProductoService = trendProductoService;
	}

	// CU: consultar el estado de tendencia de un producto.
	// GET /trends-service/trends/productos/{id}. @PathVariable toma el {id} de la URL.
	// Si no existe, el servicio lanza ResourceNotFoundException y GlobalExceptionHandler la traduce a 404.
	@GetMapping("/{id}")
	public ProductoTrendResponse obtenerPorId(@PathVariable Long id) {
		return trendProductoService.buscarPorId(id);
	}

    // CU: listar todos los productos con su detalle de tendencia (ícono + leyenda).
    @GetMapping
    public List<ProductoTrendResponse> obtenerTodosProductos() {
        return trendProductoService.buscarTodos();
    }

	// CU: registrar un like. Es POST porque MODIFICA estado (no es idempotente: cada llamada suma 1).
	// No lleva @RequestBody porque no hay nada que enviar: toda la información está en la URL.
	@PostMapping("/{id}/likes")
	public ProductoFeedbackResponse like(@PathVariable Long id) {
		return trendProductoService.registrarLike(id);
	}

	// CU: registrar un dislike (mismo criterio que el like).
	@PostMapping("/{id}/dislikes")
	public ProductoFeedbackResponse dislike(@PathVariable Long id) {
		return trendProductoService.registrarDislike(id);
	}

	// Endpoint SOLO DE PRUEBA para simular desde Postman el evento VentaRegistrada.
	// En la integración real no habría endpoint: sales-service publicaría el evento en un broker y este
	// servicio lo consumiría. @RequestBody deserializa el JSON del body del REQUEST al record VentaRegistradaEvento;
	// el return es el body de la RESPONSE (el producto ya recalculado).
	@PostMapping("/ventas/test")
	public ProductoTrendResponse registrarVentaTest(@RequestBody VentaRegistradaEvento evento) {
		trendProductoService.procesarVentaRegistrada(evento);
		return trendProductoService.buscarPorId(evento.productoId());
	}
}
