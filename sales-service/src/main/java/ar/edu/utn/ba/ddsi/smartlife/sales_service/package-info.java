/**
 * <h2>Sales Service (Servicio de Ventas) de SmartLife</h2>
 *
 * Uno de los servicios de dominio del ecosistema SmartLife (caso práctico, §2 y §4).
 * SmartLife es una arquitectura orientada a servicios: cada servicio tiene su propio
 * modelo de dominio, su propia persistencia (no hay base de datos compartida) y se
 * despliega por separado.
 *
 * Responsabilidades del Sales Service:
 * <ul>
 *   <li>Gestión de productos (alta, modificación, baja y listado).</li>
 *   <li>Registro de ventas.</li>
 *   <li>Cálculo de impuestos configurables (IVA, EO, EI).</li>
 *   <li>Notificación a organismos externos (SFFA y SVIBAA).</li>
 *   <li>Publicación del evento VentaRegistrada en el broker.</li>
 * </ul>
 *
 * <h3>Organización en capas (Clase 04 - Orquestación de CU)</h3>
 * <pre>
 *   controllers      → capa de presentación: expone la API REST
 *   services         → capa de servicios: orquesta los casos de uso
 *   models.entities  → capa de dominio: reglas de negocio (Clase 03)
 *   repositories     → capa de persistencia: guarda y recupera objetos
 *   dtos             → objetos de transferencia de datos (entrada/salida)
 *   mappers          → transforman entidades de dominio en DTOs
 *   exceptions       → excepciones propias que se traducen a códigos HTTP
 *   config           → configuración de Spring (seeder de datos)
 *   integrations     → adapters hacia sistemas externos (SFFA, SVIBAA)
 *   events           → publicación de eventos en el broker (VentaRegistrada)
 *   utils            → utilidades (generador de IDs)
 * </pre>
 *
 * Regla de oro del docente: "entre capas quiero que se conozcan solamente a través
 * de interfaces, para que no queden acoplados entre ellos". Así cada capa puede
 * reemplazar su implementación sin afectar a quien la consume.
 *
 * En el ecosistema completo, el que consume esta API es el <b>Frontend Server</b>
 * (el navegador nunca llama directo a este servicio). Por ahora se prueba con
 * Postman (ver carpeta {@code postman/}).
 */
package ar.edu.utn.ba.ddsi.smartlife.sales_service;
