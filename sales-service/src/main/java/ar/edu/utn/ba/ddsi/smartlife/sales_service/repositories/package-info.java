/**
 * <h2>Capa de persistencia: interfaces de repositorios</h2>
 *
 * Un repositorio guarda y recupera objetos de dominio. Acá solo están las
 * <b>interfaces</b>; la implementación actual (en memoria) está en {@code inmemory}.
 *
 * Mismo motivo que en los services: el service conoce la interfaz y no sabe que
 * hoy los datos están en memoria. "Si vos mañana querés persistir en una base de
 * datos relacional, el código del service no se rompe." Esto cumple con la
 * consigna del caso práctico: <b>persistencia desacoplada del dominio</b>.
 *
 * {@code findById} devuelve un {@link java.util.Optional}: puede estar vacío si no
 * se encontró nada, y eso permite encadenar {@code orElseThrow(...)} en el service.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.repositories;
