package ar.edu.utn.ba.ddsi.smartlife.sales_service.utils;

/**
 * Genera IDs incrementales (1, 2, 3, ...) para los repositorios en memoria.
 *
 * Hace falta porque no hay una base de datos que genere los IDs. Cada repositorio tiene su
 * propio generador, así que cada "tabla" arranca en 1. Por eso, después del seeder, Hogar
 * tiene id 1 y Electrónico id 2.
 */
public class GeneradorIdSecuencial {

	private long siguiente;

	public GeneradorIdSecuencial() {
		this(1L);
	}

	public GeneradorIdSecuencial(long valorInicial) {
		this.siguiente = valorInicial;
	}

	public long siguiente() {
		return siguiente++;
	}

}
