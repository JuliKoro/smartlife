package ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto.Producto;

import java.time.LocalDateTime;

/**
 * Estado máximo 🔥. Solo puede DESCENDER a {@link Normal}, y lo hace cuando el producto lleva 24 horas o más
 * sin ventas.
 * <p>
 * Limitación conocida: la regla de las 24 horas solo se evalúa cuando llega un evento (venta, like o dislike).
 * Si no llega ninguno, el producto sigue mostrando 🔥 aunque haya pasado el plazo. Resolverlo requeriría un
 * proceso periódico (p. ej. un job programado) o evaluar la regla al consultar.
 * </p>
 */
public final class EnTendencia extends EstadoTendencia {

	@Override
	// Hook del Template Method: 🔥
	public Icono icono() {
		return Icono.FIRE;
	}

	@Override
	// Hook del Template Method: 'producto comercio (categoría precio)' (el orden producto/comercio es distinto a EnAuge).
	public String leyenda(Producto producto) {
		String precio = formatoPrecio(producto.getPrecioBase());
		return producto.getNombre() + " " + producto.getComercio().getNombre()
			+ " (" + producto.getCategoria() + " " + precio + ")";
	}

	@Override
	// Los tres eventos comparten la misma regla de salida: se reutiliza un único método privado.
	public void likePara(Producto producto) {
		volverANormalSiNoTieneVentasRecientes(producto);
	}

	@Override
	public void dislikePara(Producto producto) {
		volverANormalSiNoTieneVentasRecientes(producto);
	}

	@Override
	public void nuevaVentaDe(Producto producto) {
		volverANormalSiNoTieneVentasRecientes(producto);
	}

	// Regla de las 24 horas: si no hay ninguna venta (null) o la última no es posterior a hace 24 h, se desciende a Normal.
	private void volverANormalSiNoTieneVentasRecientes(Producto producto) {
		LocalDateTime fechaUltimaVenta = producto.getFechaUltimaVenta();
		LocalDateTime hace24Horas = LocalDateTime.now().minusHours(24);
		if (fechaUltimaVenta == null || !fechaUltimaVenta.isAfter(hace24Horas)) {
			cambiarEstado(producto, new Normal());
		}
	}
}
