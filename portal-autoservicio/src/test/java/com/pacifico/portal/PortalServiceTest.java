package com.pacifico.portal;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PortalServiceTest {

    // Prueba 1: Verificar que los mensajes de error sean claros y útiles en formularios
    @Test
    public void testFormularioAcceso_REQ01_CamposVacios() {
        // Arrange
        RolRepository rolRepoMock = Mockito.mock(RolRepository.class);
        PortalService portal = new PortalService(rolRepoMock);
        
        // Act
        String resultado = portal.procesarLogin("", "12345");
        
        // Assert
        assertEquals("Error: El campo de usuario no puede estar vacío.", resultado);
    }

    // Prueba 2: Evaluar la navegación y flujos de usuario usando Mockito
    @Test
    public void testFlujoNavegacion_AccesoCatalogoRepuestos() {
        // Arrange: Se utiliza Mockito para simular las dependencias
        RolRepository rolRepoMock = Mockito.mock(RolRepository.class);
        Mockito.when(rolRepoMock.obtenerRolUsuario("cliente_01")).thenReturn("CLIENTE");
        
        PortalService portal = new PortalService(rolRepoMock);
        
        // Act
        boolean puedeNavegar = portal.verificarAccesoMenu("cliente_01", "Menu_Catalogo");

        // Assert
        assertTrue(puedeNavegar);
    }
}