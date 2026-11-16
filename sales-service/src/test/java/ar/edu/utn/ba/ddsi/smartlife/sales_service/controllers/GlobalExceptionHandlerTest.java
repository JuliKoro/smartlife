package ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers;

import ar.edu.utn.ba.ddsi.smartlife.sales_service.controllers.advice.GlobalExceptionHandler;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.dtos.api.ApiResponse;
import ar.edu.utn.ba.ddsi.smartlife.sales_service.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.common.logging.Logger;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

/**
 * Test unitario del manejo de errores: con un Logger del SDK mock se verifica qué errores
 * se registran con el Logging SDK.
 */
class GlobalExceptionHandlerTest {

	private final Logger registroDeErrores = mock(Logger.class);
	private final GlobalExceptionHandler handler = new GlobalExceptionHandler(registroDeErrores);

	@Test
	void unErrorInesperadoSeRegistraConElLoggingSdkYRespondeSinDetallesInternos() {
		IllegalStateException error = new IllegalStateException("NullPointer en algún lado");

		ResponseEntity<ApiResponse<Void>> respuesta = handler.handleUnexpected(error);

		verify(registroDeErrores).log(error);
		assertEquals(500, respuesta.getStatusCode().value());
		assertFalse(respuesta.getBody().success());
		assertEquals("Ocurrió un error interno", respuesta.getBody().error().message());
	}

	@Test
	void unErrorDeNegocioNoSeRegistraComoFalla() {
		handler.handleNotFound(new ResourceNotFoundException("No se encontró producto con id 3"));

		verifyNoInteractions(registroDeErrores);
	}
}
