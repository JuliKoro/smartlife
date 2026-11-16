package ar.edu.utn.frba.ddsi.common.logging;

/**
 * Lugar donde se persiste un error: consola, archivo, base de datos, ...
 *
 * Patrón <b>Strategy</b>: cada destino es una forma intercambiable de "registrar" un error.
 * El Logger no sabe cuáles hay: solo recorre los que le configuraron.
 */
public interface DestinoLog {

	void registrar(RegistroError registro);
}
