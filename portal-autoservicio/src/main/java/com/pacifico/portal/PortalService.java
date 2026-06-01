package com.pacifico.portal;

public class PortalService {
    
    private final RolRepository rolRepository;

    public PortalService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    public String procesarLogin(String usuario, String password) {
        // Llamamos al método refactorizado
        String error = validarCampos(usuario);
        if (error != null) {
            return error;
        }
        return "Login exitoso";
    }

    // Refactorización: Extraemos la validación a su propio método
    private String validarCampos(String usuario) {
        if (usuario == null || usuario.isEmpty()) {
            return "Error: El campo de usuario no puede estar vacío.";
        }
        return null;
    }

    public boolean verificarAccesoMenu(String usuarioId, String destino) {
        String rol = rolRepository.obtenerRolUsuario(usuarioId);
        // Llamamos al método refactorizado
        return evaluarPermisos(rol, destino);
    }

    // Refactorización: Separamos la regla de negocio para la navegación
    private boolean evaluarPermisos(String rol, String destino) {
        return "CLIENTE".equals(rol) && "Menu_Catalogo".equals(destino);
    }
}