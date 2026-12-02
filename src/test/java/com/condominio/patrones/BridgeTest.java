package com.condominio.patrones;

import com.condominio.patrones.bridge.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BridgeTest {

    @Test
    @DisplayName("Debe emitir Recibo Detallado a través del Canal PDF desacoplado")
    public void debeEmitirReciboDetalladoPorCanalPdf() {
        CanalEmisionImplementador canalPdf = new CanalEmisionPdf();
        ReciboCobranzaAbstraccion recibo = new ReciboDetallado(canalPdf);

        String resultado = recibo.emitir("A-101", "Carlos Mendoza", 220.0, 15.0);

        assertNotNull(resultado);
        assertEquals("PDF", recibo.getCanal().getNombreCanal());
        assertTrue(resultado.contains("[CANAL PDF]"));
        assertTrue(resultado.contains("RECIBO DETALLADO DE COBRANZA - DPTO A-101"));
        assertTrue(resultado.contains("Carlos Mendoza"));
        assertTrue(resultado.contains("Total Liquidado: S/ 235.00"));
        assertTrue(resultado.contains("Desglose contable completo auditado"));
    }

    @Test
    @DisplayName("Debe emitir Recibo Detallado a través del Canal Email desacoplado")
    public void debeEmitirReciboDetalladoPorCanalEmail() {
        CanalEmisionImplementador canalEmail = new CanalEmisionEmail();
        ReciboCobranzaAbstraccion recibo = new ReciboDetallado(canalEmail);

        String resultado = recibo.emitir("B-204", "Lucia Ramirez", 180.0, 0.0);

        assertNotNull(resultado);
        assertEquals("EMAIL", recibo.getCanal().getNombreCanal());
        assertTrue(resultado.contains("[CANAL EMAIL]"));
        assertTrue(resultado.contains("Notificación SMTP despachada a 'Lucia Ramirez'"));
        assertTrue(resultado.contains("Cuota Base: S/ 180.00"));
        assertTrue(resultado.contains("Total Liquidado: S/ 180.00"));
    }

    @Test
    @DisplayName("Debe emitir Recibo Resumido a través del Canal PDF desacoplado")
    public void debeEmitirReciboResumidoPorCanalPdf() {
        CanalEmisionImplementador canalPdf = new CanalEmisionPdf();
        ReciboCobranzaAbstraccion recibo = new ReciboResumido(canalPdf);

        String resultado = recibo.emitir("C-302", "Jorge Chavez", 150.0, 20.0);

        assertNotNull(resultado);
        assertTrue(resultado.contains("[CANAL PDF]"));
        assertTrue(resultado.contains("AVISO RESUMIDO DE PAGO - DPTO C-302"));
        assertTrue(resultado.contains("Total a pagar: S/ 170.00"));
    }

    @Test
    @DisplayName("Debe emitir Recibo Resumido a través del Canal Email desacoplado")
    public void debeEmitirReciboResumidoPorCanalEmail() {
        CanalEmisionImplementador canalEmail = new CanalEmisionEmail();
        ReciboCobranzaAbstraccion recibo = new ReciboResumido(canalEmail);

        String resultado = recibo.emitir("D-401", "Ana Morales", 300.0, 0.0);

        assertNotNull(resultado);
        assertTrue(resultado.contains("[CANAL EMAIL]"));
        assertTrue(resultado.contains("asunto 'AVISO RESUMIDO DE PAGO - DPTO D-401'"));
        assertTrue(resultado.contains("Total a pagar: S/ 300.00"));
    }

    @Test
    @DisplayName("Debe rechazar la instanciación de la abstracción con canal nulo")
    public void debeLanzarExcepcionSiCanalEsNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            new ReciboDetallado(null);
        });
        assertTrue(ex.getMessage().contains("El canal de emisión no puede ser nulo"));
    }
}
