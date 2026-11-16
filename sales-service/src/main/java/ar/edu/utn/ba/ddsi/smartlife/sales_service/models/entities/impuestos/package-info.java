/**
 * <h2>Impuestos</h2>
 *
 * Decisión de diseño: {@code Impuesto} es una <b>interfaz</b> y {@code IVA},
 * {@code EO} y {@code EI} son clases concretas, porque cada impuesto se calcula de
 * una forma distinta. Cada clase queda altamente cohesiva, y un impuesto nuevo es
 * una clase nueva sin modificar las existentes (Open/Closed).
 *
 * Fórmulas del enunciado (§4.2):
 * <pre>
 *   IVA = 0.21 * precioBase
 *   EO  = 0.5 * precioBase + 4 * GananciasImpositivasEO   (GananciasImpositivasEO = 4)
 *   EI  = precioBase / 4 + 0.3 * GananciasImpositivasEI   (GananciasImpositivasEI = 3.5)
 *   PrecioFinal = precioBase + suma(impuestos aplicados)
 * </pre>
 *
 * Como "los porcentajes y ganancias impositivas pueden cambiar en el futuro", los
 * coeficientes son atributos {@code static} con getter y setter.
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service.models.entities.impuestos;
