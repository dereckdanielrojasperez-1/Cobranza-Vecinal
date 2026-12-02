package com.condominio.patrones.bridge;

// Implementador concreto para emisión en formato PDF.
public class CanalEmisionPdf implements CanalEmisionImplementador {

    @Override
    public String enviarContenido(String titulo, String cuerpo, String destinatario) {
        return String.format("[CANAL PDF] Documento '%s' compilado en formato binario PDF para '%s'. Contenido: %s",
                titulo, destinatario, cuerpo);
    }

    @Override
    public String getNombreCanal() {
        return "PDF";
    }
}
