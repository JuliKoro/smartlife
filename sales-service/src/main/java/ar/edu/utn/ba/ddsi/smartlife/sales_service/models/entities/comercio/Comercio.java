package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.comercio;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.observers.ObservadorVenta;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.productos.Producto;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.ItemVenta;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.venta.Venta;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Comercio adherido a SmartLife que vende productos y registra ventas.
 *
 * Decisión de diseño: se modela lo mínimo necesario (un {@code id}), porque los comercios
 * podrían gestionarse en otro servicio no especificado en el enunciado.
 *
 * Es el <b>sujeto</b> del patrón Observer: conoce a sus interesados solo a través de la
 * interfaz {@link ObservadorVenta}, no a SFFA ni SVIBAA directamente. Así un interesado nuevo
 * no obliga a modificar esta clase (bajo acoplamiento, Open/Closed).
 *
 * {@code @Getter} (Lombok) genera los getters en tiempo de compilación.
 */
@Getter
public class Comercio {

	private long id;
	private List<Producto> productos;
    private List<Venta> ventas;
	private List<ObservadorVenta> observadores;

	public Comercio(long id) {
		this.id = id;
		this.productos = new ArrayList<>();
		this.observadores = new ArrayList<>();
        this.ventas = new ArrayList<>();
	}

    // Agrega los productos y deja a cada uno apuntando a este comercio (relación bidireccional)
    public void agregarProducto(Producto ... productos) {
        for (Producto producto : productos) {
            producto.setComercio(this);
            this.productos.add(producto);
        }
    }

    // Quita el producto y rompe la referencia en las dos puntas
    public void quitarProducto(Producto producto) {
        if (this.productos.remove(producto)) {
            producto.setComercio(null);
        }
    }

    public boolean vende(Producto producto) {
        return this.productos.contains(producto);
    }

    public void agregarObservadores(ObservadorVenta ... observadores) {
        Collections.addAll(this.observadores, observadores);
    }

    // Regla de negocio: un comercio solo puede registrar ventas de productos que vende.
    // Si se cumple, guarda la venta, la asocia a este comercio y notifica a todos los
    // observadores (patrón Observer).
    // El service que llama a este método no sabe quiénes son los interesados.
    public void agregarVenta(Venta venta) {
        if(!sonTodosProductosPropios(venta.getItems().stream().map(ItemVenta::getProducto).toList())) {
            throw new IllegalArgumentException("El comercio no puede registrar ventas de productos que no vende");
        }
        venta.setComercio(this);
        this.ventas.add(venta);
        this.observadores.forEach(o -> o.serNotificadoDe(venta));
    }

	public void eliminarObservador(ObservadorVenta observador) {
		this.observadores.remove(observador);
	}

    private boolean sonTodosProductosPropios(List<Producto> productos) {
        return this.productos.containsAll(productos);
    }
}
