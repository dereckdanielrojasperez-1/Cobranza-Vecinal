package com.condominio.patrones;

import com.condominio.gui.util.AuditorVisual;
import com.condominio.gui.util.EstilosUI;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Fase 3: Auditoría Visual y Estética Glassmorphism")
public class AuditorVisualTest {

    @Test
    @DisplayName("Cálculo de ratios de contraste según estándar WCAG 2.1")
    public void testCalculoContrasteWCAG() {
        // Blanco sobre negro puro = 21:1
        double ratioMax = AuditorVisual.calcularRatioContraste(Color.WHITE, Color.BLACK);
        assertEquals(21.0, ratioMax, 0.1);

        // Texto principal (#DFE7F0) sobre Fondo Principal (#0B131E)
        double ratioTextoCanvas = AuditorVisual.calcularRatioContraste(EstilosUI.TEXTO_PRINCIPAL, EstilosUI.FONDO_PRINCIPAL);
        assertTrue(ratioTextoCanvas >= 10.0, "El contraste texto/fondo debe ser >= 10:1 (obtenido: " + ratioTextoCanvas + ")");

        // Texto oscuro (#0D1520) sobre Botón Dorado (#E8A33D)
        double ratioBoton = AuditorVisual.calcularRatioContraste(new Color(0x0D, 0x15, 0x20), EstilosUI.DORADO_PRINCIPAL);
        assertTrue(ratioBoton >= 4.5, "El texto de botón primario debe cumplir WCAG AA >= 4.5:1 (obtenido: " + ratioBoton + ")");
    }

    @Test
    @DisplayName("Validación de paleta congelada institucional")
    public void testPaletaCongelada() {
        int rgbFondo = EstilosUI.FONDO_PRINCIPAL.getRGB() & 0xFFFFFF;
        int rgbDorado = EstilosUI.DORADO_PRINCIPAL.getRGB() & 0xFFFFFF;
        int rgbMenta = EstilosUI.ACENTO_INMUEBLES.getRGB() & 0xFFFFFF;
        int rgbLavanda = EstilosUI.ACENTO_RESIDENTES.getRGB() & 0xFFFFFF;
        int rgbAmbar = EstilosUI.ACENTO_COBRANZAS.getRGB() & 0xFFFFFF;
        int rgbCielo = EstilosUI.ACENTO_OPERACIONES.getRGB() & 0xFFFFFF;

        assertTrue(AuditorVisual.PALETA_CONGELADA_RGB.contains(rgbFondo));
        assertTrue(AuditorVisual.PALETA_CONGELADA_RGB.contains(rgbDorado));
        assertTrue(AuditorVisual.PALETA_CONGELADA_RGB.contains(rgbMenta));
        assertTrue(AuditorVisual.PALETA_CONGELADA_RGB.contains(rgbLavanda));
        assertTrue(AuditorVisual.PALETA_CONGELADA_RGB.contains(rgbAmbar));
        assertTrue(AuditorVisual.PALETA_CONGELADA_RGB.contains(rgbCielo));
    }

    @Test
    @DisplayName("Ejecución de auditoría visual y generación de capturas offscreen")
    public void testAuditoriaVisualYGeneracionOffscreen() {
        AuditorVisual.ResultadoAuditoria res = AuditorVisual.ejecutarAuditoria(null);
        assertNotNull(res);

        // Verificar que se crearon los directorios y el reporte
        File rep = new File("./auditoria_visual/reporte_auditoria.txt");
        assertTrue(rep.exists(), "El archivo reporte_auditoria.txt debe haber sido generado");

        File dir720 = new File("./auditoria_visual/1280x720");
        File dir1080 = new File("./auditoria_visual/1920x1080");
        assertTrue(dir720.exists() && dir720.isDirectory(), "Debe existir la carpeta auditoria_visual/1280x720");
        assertTrue(dir1080.exists() && dir1080.isDirectory(), "Debe existir la carpeta auditoria_visual/1920x1080");
    }
}
