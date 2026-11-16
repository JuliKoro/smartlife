package ar.edu.utn.ba.ddsi.smartlife.sales_service.events;

/**
 * Nombres compartidos del broker de SmartLife.
 *
 * En RabbitMQ, un productor no publica directo en una cola sino en un <b>exchange</b>.
 * Un exchange de tipo <i>topic</i> reparte cada mensaje a las colas cuya <i>binding key</i>
 * coincide con la <b>routing key</b> del mensaje (por ejemplo, el Trends Service puede
 * suscribirse a {@code venta.*}).
 */
public final class EventosSmartLife {

	/** Tópico común donde publican todos los servicios (exchange de tipo topic). */
	public static final String EXCHANGE_EVENTOS = "eventos";

	/** Routing key del evento VentaRegistrada. */
	public static final String ROUTING_KEY_VENTA_REGISTRADA = "venta.registrada";

	/** Nombre del evento; viaja también como header del mensaje ("tipoEvento"). */
	public static final String VENTA_REGISTRADA = "VentaRegistrada";

	public static final String HEADER_TIPO_EVENTO = "tipoEvento";

	private EventosSmartLife() {
		// solo constantes: no se instancia
	}
}
