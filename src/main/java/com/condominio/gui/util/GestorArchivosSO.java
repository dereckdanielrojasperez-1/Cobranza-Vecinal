package com.condominio.gui.util;

import lombok.extern.slf4j.Slf4j;

import javax.swing.*;
import java.awt.*;
import java.io.File;

// Utilidad de apertura segura de archivos en el sistema operativo.
@Slf4j
public class GestorArchivosSO {

    private GestorArchivosSO() {
    }

    // Abre un archivo en el visor predeterminado o navegador alternativo.
    public static void abrirArchivoSeguro(File archivo, Component padre) {
        if (archivo == null || !archivo.exists()) {
            JOptionPane.showMessageDialog(padre,
                    "El archivo solicitado no se encuentra en el disco.",
                    "Archivo no disponible", JOptionPane.WARNING_MESSAGE);
            return;
        }

        File abs = archivo.getAbsoluteFile();
        String ruta = abs.getAbsolutePath();
        String nombreMin = abs.getName().toLowerCase();

        // 1. Intento estándar mediante AWT Desktop
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
                Desktop.getDesktop().open(abs);
                return;
            }
        } catch (Exception exDesktop) {
            log.warn("Desktop.open falló para {}: {}. Aplicando fallback nativo...", abs.getName(), exDesktop.getMessage());
        }

        // 2. Fallback especializado en Windows para documentos PDF
        if (nombreMin.endsWith(".pdf")) {
            try {
                Process p = new ProcessBuilder("cmd", "/c", "start", "msedge", "\"" + ruta + "\"").start();
                if (p != null) return;
            } catch (Exception ignored) {
                try {
                    Process p2 = new ProcessBuilder("cmd", "/c", "start", "chrome", "\"" + ruta + "\"").start();
                    if (p2 != null) return;
                } catch (Exception ignored2) {}
            }
        }

        // 3. Fallback para planillas Excel y CSV
        if (nombreMin.endsWith(".csv") || nombreMin.endsWith(".xlsx")) {
            try {
                Process p = new ProcessBuilder("cmd", "/c", "start", "excel", "\"" + ruta + "\"").start();
                if (p != null) return;
            } catch (Exception ignored) {}
        }

        // 4. Fallback genérico mediante comando start del shell
        try {
            Process pCmd = new ProcessBuilder("cmd", "/c", "start", "\"\"", "\"" + ruta + "\"").start();
            if (pCmd != null) return;
        } catch (Exception exCmd) {
            log.warn("Comando shell 'start' no disponible: {}", exCmd.getMessage());
        }

        // 5. Apertura de la carpeta contenedora en el Explorador de Archivos
        try {
            new ProcessBuilder("explorer.exe", "/select,", ruta).start();
        } catch (Exception exExp) {
            JOptionPane.showMessageDialog(padre,
                    "Documento generado exitosamente en:\n" + ruta,
                    "Documento Generado", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
