package com.condominio.patrones.bridge;

// Implementador Bridge para canales de emisión de comprobantes.
public interface CanalEmisionImplementador {

    String enviarContenido(String titulo, String cuerpo, String destinatario);

    String getNombreCanal();
}
