package ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto.Producto;
import lombok.Setter;

/**
 * Estado inicial 📊. Un producto en Normal solo puede ASCENDER a {@link EnAuge} por ventas; likes y dislikes
 * no lo afectan.
 * <p>
 * Transición: Normal --(ventas en este estado &gt; umbral)--&gt; EnAuge.
 * </p>
 */
public final class Normal extends EstadoTendencia {
    @Setter
    // static: el umbral es una REGLA DE NEGOCIO compartida por todas las instancias, no un dato de cada producto.
    // Con @Setter (Lombok) se puede configurar sin recompilar (ver DataInitializer, que lo baja para probar con Postman).
    private static int ventasMinimasParaAscender = 1000;

	@Override
	// Hook del Template Method: 📊
	public Icono icono() {
		return Icono.CHART;
	}

	@Override
	// Hook del Template Method: formato 'comercio producto categoría'.
	public String leyenda(Producto producto) {
		return producto.getComercio().getNombre() + " " + producto.getNombre() + " " + producto.getCategoria();
	}

	@Override
	// Normal ignora likes: no tiene transición asociada.
	public void likePara(Producto producto) {
        //
	}

	@Override
	public void dislikePara(Producto producto) {
        //
	}

	@Override
	// Única transición posible desde Normal. Se compara contra las ventas EN ESTE estado, no el total histórico.
	public void nuevaVentaDe(Producto producto) {
		if (ventasEnEsteEstado(producto) > ventasMinimasParaAscender) {
			cambiarEstado(producto, new EnAuge());
		}
	}
}
