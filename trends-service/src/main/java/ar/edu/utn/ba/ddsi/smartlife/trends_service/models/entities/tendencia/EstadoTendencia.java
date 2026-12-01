package ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto.Producto;

import java.util.Locale;

/**
 * Clase abstracta que combina DOS patrones (Clase 06):
 * <h3>1) State: cosificación del comportamiento</h3>
 * <p>
 * Cada nivel de tendencia (Normal, EnAuge, EnTendencia) es una clase concreta que implementa su propio
 * comportamiento ante {@link #nuevaVentaDe}, {@link #likePara} y {@link #dislikePara}. El {@code Producto}
 * (contexto) delega en su estado actual y éste puede reemplazarlo con {@link #cambiarEstado}.
 * Se descartó modelar los niveles con herencia de Producto porque un objeto no puede cambiar de clase en runtime;
 * con State solo se cambia la referencia. Así desaparecen los {@code if (nivel == ...)}.
 * </p>
 * <h3>2) Template Method: {@link #detalle}</h3>
 * <p>
 * {@code detalle} define el ESQUELETO invariable del algoritmo ("ícono - leyenda") y es {@code final} para que
 * ninguna subclase lo altere. Los pasos que varían son los métodos abstractos {@link #icono()} y
 * {@link #leyenda(Producto)}, que cada estado concreto completa.
 * </p>
 * <h3>Contadores relativos al estado</h3>
 * <p>
 * Las reglas se miden desde que el producto ENTRÓ al estado (no desde siempre). Por eso al cambiar de estado se
 * toma una 'foto' de ventas/likes/dislikes ({@link #iniciarDesde}) y se calcula la diferencia con
 * {@code *EnEsteEstado}. Es una consecuencia del enunciado: p. ej. 'más de 50.000 ventas EN el nivel En auge'.
 * </p>
 */
public abstract class EstadoTendencia {
	// Foto del producto al momento de entrar a este estado. Cada estado es una instancia nueva
	// (new Normal(), new EnAuge()...), por eso estos contadores arrancan limpios en cada transición.
	private long ventasIniciales;
	private long likesIniciales;
	private long dislikesIniciales;

	// Paso variable #1 del Template Method (la leyenda cambia de formato en cada estado).
	public abstract String leyenda(Producto producto);

    // Paso variable #2 del Template Method (📊 / 🚀 / 🔥).
    public abstract Icono icono();

	// TEMPLATE METHOD: algoritmo fijo (ícono + ' - ' + leyenda). 'final' impide que las subclases lo cambien;
	// solo pueden personalizar los hooks icono() y leyenda().
	public final String detalle(Producto producto) {
		return icono().texto() + " - " + leyenda(producto);
	}

	// Métodos del State: cada estado concreto resuelve cómo reaccionar a cada evento (y si transiciona).
	public abstract void likePara(Producto producto);

	public abstract void dislikePara(Producto producto);

	public abstract void nuevaVentaDe(Producto producto);

	// Toma la foto de los contadores. La llama cambiarEstado sobre el estado NUEVO.
	protected final void iniciarDesde(Producto producto) {
		this.ventasIniciales = producto.getVentasAcumuladas();
		this.likesIniciales = producto.getLikes();
		this.dislikesIniciales = producto.getDislikes();
	}

	// Ventas acumuladas desde que el producto entró a este estado. Math.max(0, ..) evita valores negativos.
	protected final long ventasEnEsteEstado(Producto producto) {
		return Math.max(0, producto.getVentasAcumuladas() - this.ventasIniciales);
	}

	protected final long likesEnEsteEstado(Producto producto) {
		return Math.max(0, producto.getLikes() - this.likesIniciales);
	}

	protected final long dislikesEnEsteEstado(Producto producto) {
		return Math.max(0, producto.getDislikes() - this.dislikesIniciales);
	}

	// TRANSICIÓN de estado: es el estado actual quien decide y ejecuta el cambio (no el Producto ni el
	// servicio). Orden: primero se inicializan los contadores del estado nuevo y luego se reemplaza la
	// referencia en el producto. El estado anterior queda sin referencias y lo recoge el Garbage Collector.
	protected final void cambiarEstado(Producto producto, EstadoTendencia nuevoEstado) {
		nuevoEstado.iniciarDesde(producto);
		producto.setEstado(nuevoEstado);
	}

	// Utilidad compartida por las leyendas: muestra '250000' en vez de '250000.0' y usa Locale.US para
	// que el formato no dependa de la configuración regional de la máquina.
	protected static String formatoPrecio(double precioBase) {
		if (precioBase == (long) precioBase) {
			return String.format(Locale.US, "%d", (long) precioBase);
		}
		return String.format(Locale.US, "%s", precioBase);
	}
}
