package ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.producto;

import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.comercio.Comercio;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia.EstadoTendencia;
import ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia.Normal;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Producto tal como lo ve el Trends Service: una vista reducida del producto (sin stock ni lógica de
 * ventas, que son de otros microservicios; se comparte solo el ID).
 * <p>
 * Es el CONTEXTO del patrón State: guarda una referencia a su {@link EstadoTendencia} actual y le delega todo
 * el comportamiento que cambia según el nivel de tendencia (qué hacer ante una venta, un like, un dislike y
 * cómo mostrarse). Cuando el estado decide cambiar, se reemplaza esa referencia ({@link #setEstado}).
 * </p>
 * <p>
 * Anotaciones Lombok: {@code @Getter/@Setter} generan accesores, {@code @Builder} permite armar instancias
 * de forma legible y {@code @AllArgsConstructor} es requerido por el builder.
 * </p>
 */
@Getter
@Setter
@AllArgsConstructor
@Builder
public class Producto {

	private Long id;
	private Comercio comercio;
	private String nombre;
	private String categoria;
	private double precioBase;
	private int ventasAcumuladas;
	private int likes;
	private int dislikes;
	private LocalDateTime fechaUltimaVenta;
	// Referencia al estado actual (patrón State). Es lo que cambia en runtime; el Producto nunca pregunta
	// '¿en qué nivel estás?' con un if, simplemente delega.
	private EstadoTendencia estado;

	// Todo producto nuevo arranca en el nivel más bajo: Normal.
	public Producto() {
		this.estado = new Normal();
	}

	// Primero actualiza los datos del producto y recién después le avisa al estado, para que éste evalúe
	// la transición con los números ya actualizados.
	public void registrarVenta(int cantidad) {
		this.ventasAcumuladas += cantidad;
		this.fechaUltimaVenta = LocalDateTime.now();
		this.estado.nuevaVentaDe(this);
	}

	public void recibirLike() {
		this.likes++;
		this.estado.likePara(this);
	}

	public void recibirDislike() {
		this.dislikes++;
		this.estado.dislikePara(this);
	}

	// Delegación pura al estado: dispara el Template Method EstadoTendencia.detalle(producto).
	public String detalle() {
		return estado.detalle(this);
	}
}
