package ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto.Producto;
import lombok.Setter;

/**
 * Estado intermedio 🚀. Puede ASCENDER a {@link EnTendencia} o DESCENDER a {@link Normal}.
 * <ul>
 * <li>Asciende si, dentro de este estado, supera las ventas Y los likes mínimos (ambas condiciones).</li>
 * <li>Desciende si acumula suficientes dislikes en este estado.</li>
 * </ul>
 */
public final class EnAuge extends EstadoTendencia {
    @Setter
    // Umbrales estáticos y configurables (reglas de negocio compartidas). Ver DataInitializer.
    private static int ventasMinimasParaAscender = 50000;

    @Setter
    private static int likesMinimasParaAscender = 20000;

    @Setter
    private static int likesMinimosParaDescender = 5000;

	@Override
	// Hook del Template Method: 🚀
	public Icono icono() {
		return Icono.ROCKET;
	}

	@Override
	// Hook del Template Method: 'comercio producto (categoría precio)'.
	public String leyenda(Producto producto) {
		String precio = formatoPrecio(producto.getPrecioBase());
		return producto.getComercio().getNombre() + " " + producto.getNombre()
			+ " (" + producto.getCategoria() + " " + precio + ")";
	}

	// Condición de ascenso: AMBOS umbrales (ventas y likes) medidos desde que entró a EnAuge.
	private boolean cumpleParaEnTendencia(Producto producto) {
		return ventasEnEsteEstado(producto) > ventasMinimasParaAscender
                && likesEnEsteEstado(producto) > likesMinimasParaAscender;
	}

	// Reutilizado por likePara y nuevaVentaDe: tanto un like como una venta pueden completar la condición.
	private void promoverSiCorresponde(Producto producto) {
		if (cumpleParaEnTendencia(producto)) {
			cambiarEstado(producto, new EnTendencia());
		}
	}

	@Override
	public void likePara(Producto producto) {
		promoverSiCorresponde(producto);
	}

	@Override
	// Transición de descenso EnAuge -> Normal (por dislikes en este estado).
	public void dislikePara(Producto producto) {
		if (dislikesEnEsteEstado(producto) >= likesMinimosParaDescender) {
			cambiarEstado(producto, new Normal());
		}
	}

	@Override
	public void nuevaVentaDe(Producto producto) {
		promoverSiCorresponde(producto);
	}
}
