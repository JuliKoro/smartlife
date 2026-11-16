package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.venta.VentaDetalle;

/**
 * Publica los eventos del Sales Service en el broker.
 *
 * Es una interfaz por el mismo motivo que los repositorios: el service no sabe si hay un
 * RabbitMQ real detrás o si el evento solo se registra en el log. Se cambia la
 * implementación por configuración, sin tocar el service.
 */
public interface PublicadorDeEventos {

	/** Publica el evento VentaRegistrada con el detalle completo de la venta. */
	void publicarVentaRegistrada(VentaDetalle venta);
}
