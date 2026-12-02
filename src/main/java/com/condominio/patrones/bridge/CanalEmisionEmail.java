package com.condominio.patrones.bridge;

// Implementador concreto para despacho por correo electrónico (SMTP).
public class CanalEmisionEmail implements CanalEmisionImplementador {

    @Override
    public String enviarContenido(String titulo, String cuerpo, String destinatario) {
        return String.format("[CANAL EMAIL] Notificación SMTP despachada a '%s' con asunto '%s'. Mensaje: %s",
                destinatario, titulo, cuerpo);
    }

    @Override
    public String getNombreCanal() {
        return "EMAIL";
    }
}
