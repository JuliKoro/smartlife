package ar.edu.utn.ba.ddsi.smartlife.trends_service.models.entities.tendencia;

/**
 * Value object que representa un ícono (emoji) con un code point Unicode.
 * <p>
 * Se arma con el code point (p. ej. 0x1F680) en lugar de escribir el emoji literal en el código fuente, para
 * evitar problemas de codificación del archivo. Constructor privado + constantes estáticas: solo existen los
 * íconos definidos acá (CHART, ROCKET, FIRE).
 * </p>
 */
public final class Icono {

	public static final Icono CHART = new Icono(new int[]{0x1F4CA});
	public static final Icono ROCKET = new Icono(new int[]{0x1F680});
	public static final Icono FIRE = new Icono(new int[]{0x1F525});

	private final int[] internalEncoding;

	private Icono(int[] internalEncoding) {
		this.internalEncoding = internalEncoding;
	}

	public String texto() {
		return new String(internalEncoding, 0, internalEncoding.length);
	}
}
