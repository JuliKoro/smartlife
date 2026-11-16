package ar.edu.utn.ba.ddsi.smartlife.sales_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del Sales Service.
 *
 * {@code @SpringBootApplication} activa la configuración automática de Spring Boot y el
 * escaneo de componentes: Spring recorre este paquete y sus subpaquetes buscando clases
 * anotadas ({@code @RestController}, {@code @Service}, {@code @Repository},
 * {@code @Configuration}, ...), las instancia como <b>beans</b> y les inyecta sus
 * dependencias. Por eso nunca hacemos {@code new} de un controller, service o repositorio.
 *
 * El puerto se configura en {@code application.yaml} ({@code server.port: 8082}).
 * Por defecto Spring Boot usa el 8080.
 */
@SpringBootApplication
public class SalesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesServiceApplication.class, args);
	}

}
