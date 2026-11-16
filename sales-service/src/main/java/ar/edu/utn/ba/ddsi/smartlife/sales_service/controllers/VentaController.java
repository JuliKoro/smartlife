package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.api.ApiResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaCreateRequest;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.services.VentaService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone el endpoint del caso de uso "Registrar ventas".
 *
 * Solo tiene un endpoint porque es lo único que pide el caso de uso (KISS / YAGNI).
 * Según el caso práctico, el registro de venta es un ejemplo de comunicación
 * <b>sincrónica</b> (REST): el que llama espera la respuesta.
 * Mismo esquema que {@link ProductoController}: conoce la interfaz del service,
 * recibe y devuelve DTOs y no tiene lógica de negocio.
 * También registra cada request que llega con el logger que genera {@code @Slf4j}.
 */
@Slf4j
@RestController
@RequestMapping("/sales-service/ventas")
public class VentaController {

	private final VentaService ventaService; // interfaz, inyectada por Spring

	public VentaController(VentaService ventaService) {
		this.ventaService = ventaService;
	}

	/**
	 * POST /sales-service/ventas → registrar una venta con uno o varios items.
	 * Responde 201 Created con los totales de la venta.
	 * Ejemplo de body: {"comercioId": 1, "items": [{"productoId": 1, "cantidad": 2}]}
	 */
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ApiResponse<VentaResponse> create(@Valid @RequestBody VentaCreateRequest request) { // @Valid → Bean Validation
		log.info("POST /sales-service/ventas body={}", request);
		return ApiResponse.ok(ventaService.create(request)); // respuesta estándar { success, data }
	}
}
