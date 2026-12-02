package com.condominio.service.chatbot;

import com.condominio.modelo.seguridad.RolUsuario;
import com.condominio.patrones.facade.CobranzaFachada;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChatbotServiceTest {

    private CobranzaFachada fachada;
    private IChatbotService chatbotService;

    @BeforeEach
    public void configurarEntorno() {
        fachada = new CobranzaFachada();
        chatbotService = new ChatbotServiceImpl(fachada, null, null, null);
    }

    @Test
    @DisplayName("Administrador debe auditar finanzas y exportar vouchers en PDF y planillas en Excel")
    public void testAdminAuditoriaYExportaciones() {
        // 1. Auditoría de recaudación
        RespuestaChatbotDTO respAuditoria = chatbotService.procesarMensaje(
                "auditar recaudacion y gastos del condominio", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respAuditoria);
        assertEquals(TipoRespuestaChatbot.TEXTO, respAuditoria.getTipo());
        assertTrue(respAuditoria.getTextoRespuesta().contains("AUDITORIA FINANCIERA GENERAL"));

        // 2. Generación de voucher de pago en PDF
        RespuestaChatbotDTO respVoucher = chatbotService.procesarMensaje(
                "generar voucher de pago depto 101 por monto 200 en pdf", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respVoucher);
        assertEquals(TipoRespuestaChatbot.REPORTE_PDF, respVoucher.getTipo());
        assertNotNull(respVoucher.getArchivoGenerado());
        assertTrue(respVoucher.getArchivoGenerado().exists());
        assertTrue(respVoucher.getArchivoGenerado().getName().endsWith(".pdf"));

        // 3. Exportación a Excel / CSV
        RespuestaChatbotDTO respExcel = chatbotService.procesarMensaje(
                "exportar resumen de pagos a excel", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respExcel);
        assertEquals(TipoRespuestaChatbot.REPORTE_EXCEL, respExcel.getTipo());
        assertNotNull(respExcel.getArchivoGenerado());
        assertTrue(respExcel.getArchivoGenerado().exists());
        assertTrue(respExcel.getArchivoGenerado().getName().endsWith(".csv"));
    }

    @Test
    @DisplayName("Administrador debe ejecutar acciones CRUD conversacionales (emitir cuotas y registrar incidentes)")
    public void testAdminComandosCrud() {
        RespuestaChatbotDTO respCuota = chatbotService.procesarMensaje(
                "emitir cuota 102 monto 185", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respCuota);
        assertEquals(TipoRespuestaChatbot.ACCION_CRUD, respCuota.getTipo());
        assertTrue(respCuota.getTextoRespuesta().contains("Acción CRUD completada"));

        RespuestaChatbotDTO respIncidente = chatbotService.procesarMensaje(
                "registrar incidente filtracion en sotano 2", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respIncidente);
        assertEquals(TipoRespuestaChatbot.ACCION_CRUD, respIncidente.getTipo());
        assertTrue(respIncidente.getTextoRespuesta().contains("registrado la novedad"));
    }

    @Test
    @DisplayName("Presidente y Residente deben consultar metodos de pago (Yape/Plin/BCP) y desglose de su consumo")
    public void testPresidenteMetodosPagoYConsumo() {
        // Métodos de pago
        RespuestaChatbotDTO respPago = chatbotService.procesarMensaje(
                "¿cómo pagar con Yape o Plin?", RolUsuario.RESIDENTE, "101"
        );
        assertNotNull(respPago);
        assertEquals(TipoRespuestaChatbot.TEXTO, respPago.getTipo());
        assertTrue(respPago.getTextoRespuesta().contains("Yape / Plin"));
        assertTrue(respPago.getTextoRespuesta().contains("BCP"));

        // Desglose de consumo y piso
        RespuestaChatbotDTO respConsumo = chatbotService.procesarMensaje(
                "consultar mi consumo y detalles de mi piso", RolUsuario.RESIDENTE, "101"
        );
        assertNotNull(respConsumo);
        assertEquals(TipoRespuestaChatbot.TEXTO, respConsumo.getTipo());
        assertTrue(respConsumo.getTextoRespuesta().contains("Departamento 101"));
        assertTrue(respConsumo.getTextoRespuesta().contains("Piso 1"));
    }

    @Test
    @DisplayName("Presidente y Residente deben tener restricción estricta RBAC para exportar PDF o Excel financiero")
    public void testPresidenteRestriccionRbacExportacion() {
        // Intento de exportar PDF
        RespuestaChatbotDTO respPdf = chatbotService.procesarMensaje(
                "exportar reporte financiero a pdf", RolUsuario.RESIDENTE, "101"
        );
        assertNotNull(respPdf);
        assertEquals(TipoRespuestaChatbot.RESTRICCION_RBAC, respPdf.getTipo());
        assertNull(respPdf.getArchivoGenerado());
        assertTrue(respPdf.getTextoRespuesta().contains("Acceso Restringido"));

        // Intento de descargar Excel
        RespuestaChatbotDTO respExcel = chatbotService.procesarMensaje(
                "descargar padron general en excel", RolUsuario.RESIDENTE, "101"
        );
        assertNotNull(respExcel);
        assertEquals(TipoRespuestaChatbot.RESTRICCION_RBAC, respExcel.getTipo());
        assertNull(respExcel.getArchivoGenerado());
        assertTrue(respExcel.getTextoRespuesta().contains("Acceso Restringido"));
    }

    @Test
    @DisplayName("Conserje y Limpieza deben consultar estado operativo y ejecutar CRUD de bitacora y visitas")
    public void testGerenteLimpiezaYOperaciones() {
        // Estado de limpieza de áreas comunes
        RespuestaChatbotDTO respLimpieza = chatbotService.procesarMensaje(
                "estado de limpieza de áreas comunes y piscina", RolUsuario.CONSERJE, "101"
        );
        assertNotNull(respLimpieza);
        assertEquals(TipoRespuestaChatbot.TEXTO, respLimpieza.getTipo());
        assertTrue(respLimpieza.getTextoRespuesta().contains("BITACORA DE LIMPIEZA"));

        // CRUD de incidencias
        RespuestaChatbotDTO respIncidente = chatbotService.procesarMensaje(
                "registrar incidente bombilla quemada en escalera torre B", RolUsuario.CONSERJE, "101"
        );
        assertNotNull(respIncidente);
        assertEquals(TipoRespuestaChatbot.ACCION_CRUD, respIncidente.getTipo());
        assertTrue(respIncidente.getTextoRespuesta().contains("Acción CRUD completada"));

        // CRUD de visitas
        RespuestaChatbotDTO respVisita = chatbotService.procesarMensaje(
                "registrar visita Juan Perez dni 87654321 depto 101 motivo delivery", RolUsuario.CONSERJE, "101"
        );
        assertNotNull(respVisita);
        assertEquals(TipoRespuestaChatbot.ACCION_CRUD, respVisita.getTipo());
        assertTrue(respVisita.getTextoRespuesta().contains("Visita registrada formalmente"));
    }

    @Test
    @DisplayName("Conserje y Limpieza deben tener restricción estricta RBAC para exportar PDF/Excel contable")
    public void testGerenteRestriccionRbacFinanciera() {
        RespuestaChatbotDTO respPdf = chatbotService.procesarMensaje(
                "exportar balance financiero pdf", RolUsuario.CONSERJE, "101"
        );
        assertNotNull(respPdf);
        assertEquals(TipoRespuestaChatbot.RESTRICCION_RBAC, respPdf.getTipo());
        assertNull(respPdf.getArchivoGenerado());
        assertTrue(respPdf.getTextoRespuesta().contains("Acceso Restringido"));
    }

    @Test
    @DisplayName("Modo Limpieza debe restablecer el historial y contexto conversacional")
    public void testModoLimpiezaConversacion() {
        chatbotService.procesarMensaje("hola asistente", RolUsuario.ADMINISTRADOR, "101");
        chatbotService.procesarMensaje("auditar costos", RolUsuario.ADMINISTRADOR, "101");
        assertTrue(chatbotService.getHistorial().size() >= 2);

        RespuestaChatbotDTO respLimpieza = chatbotService.procesarMensaje(
                "modo limpieza", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respLimpieza);
        assertEquals(TipoRespuestaChatbot.LIMPIEZA_CONVERSACION, respLimpieza.getTipo());
        assertTrue(respLimpieza.getTextoRespuesta().contains("Modo Limpieza aplicado"));

        // Historial reiniciado con mensaje de bienvenida limpio
        List<MensajeChatbotDTO> historial = chatbotService.getHistorial();
        assertEquals(1, historial.size());
        assertEquals(MensajeChatbotDTO.Emisor.ASISTENTE, historial.get(0).getEmisor());
    }

    @Test
    @DisplayName("Modo Instructivo debe desencadenar la señal de Spotlight Tutorial")
    public void testModoInstructivoTrigger() {
        RespuestaChatbotDTO respTutorial = chatbotService.procesarMensaje(
                "iniciar modo instructivo tutorial guiado", RolUsuario.RESIDENTE, "101"
        );
        assertNotNull(respTutorial);
        assertEquals(TipoRespuestaChatbot.TUTORIAL_SPOTLIGHT, respTutorial.getTipo());
        assertTrue(respTutorial.getTextoRespuesta().contains("Modo Instructivo"));
    }

    @Test
    @DisplayName("Conmutacion de Modo Voz debe alternar estado del sintetizador")
    public void testModoVozConmutacion() {
        chatbotService.setModoVozHabilitado(false);
        assertFalse(chatbotService.isModoVozHabilitado());

        RespuestaChatbotDTO respActivar = chatbotService.procesarMensaje(
                "activar voz", RolUsuario.ADMINISTRADOR, "101"
        );
        assertTrue(chatbotService.isModoVozHabilitado());
        assertTrue(respActivar.getTextoRespuesta().contains("Modo Voz activado"));

        RespuestaChatbotDTO respDesactivar = chatbotService.procesarMensaje(
                "desactivar voz", RolUsuario.ADMINISTRADOR, "101"
        );
        assertFalse(chatbotService.isModoVozHabilitado());
        assertTrue(respDesactivar.getTextoRespuesta().contains("Modo Voz desactivado"));
    }

    @Test
    @DisplayName("El chatbot debe responder a saludos de manera limpia, concisa y empática")
    public void testInteraccionSaludoCordial() {
        RespuestaChatbotDTO resp = chatbotService.procesarMensaje(
                "hola que tal?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(resp);
        assertEquals(TipoRespuestaChatbot.TEXTO, resp.getTipo());
        assertTrue(resp.getTextoRespuesta().contains("Hola"));
        assertNotNull(resp.getSugerenciasAccion());
        assertFalse(resp.getSugerenciasAccion().isEmpty());
    }

    @Test
    @DisplayName("El chatbot debe orientar al usuario cuando indica que no sabe manejar el sistema")
    public void testInteraccionAyudaManejoInduccion() {
        RespuestaChatbotDTO resp = chatbotService.procesarMensaje(
                "no se manejar, quiero que me ayudes a manejarlo", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(resp);
        assertEquals(TipoRespuestaChatbot.TEXTO, resp.getTipo());
        assertTrue(resp.getTextoRespuesta().contains("Panel Lateral"));
        assertTrue(resp.getTextoRespuesta().contains("Modo Instructivo"));
        assertTrue(resp.getSugerenciasAccion().contains("Iniciar modo instructivo"));
    }

    @Test
    @DisplayName("El chatbot debe responder preguntas frecuentes sobre como registrar pagos y morosidad")
    public void testPreguntasFrecuentesCobranzaYMorosidad() {
        RespuestaChatbotDTO respPago = chatbotService.procesarMensaje(
                "¿cómo registro un pago?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respPago);
        assertTrue(respPago.getTextoRespuesta().contains("Para registrar un pago de cuota"));
        assertTrue(respPago.getTextoRespuesta().contains("registrar pago depto"));

        RespuestaChatbotDTO respMora = chatbotService.procesarMensaje(
                "¿qué pasa si un vecino no paga?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respMora);
        assertTrue(respMora.getTextoRespuesta().contains("Gestión de Morosidad"));
        assertTrue(respMora.getTextoRespuesta().contains("MOROSO"));
    }

    @Test
    @DisplayName("El chatbot debe explicar la estructura de módulos del sistema")
    public void testPreguntaModulosDelSistema() {
        RespuestaChatbotDTO resp = chatbotService.procesarMensaje(
                "¿qué módulos tiene el sistema?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(resp);
        assertTrue(resp.getTextoRespuesta().contains("Dashboard"));
        assertTrue(resp.getTextoRespuesta().contains("Finanzas"));
        assertTrue(resp.getTextoRespuesta().contains("Operaciones"));
    }

    @Test
    @DisplayName("IA Local: Respuestas de caja, dinero y deudores en tiempo real desde la BD")
    public void testIALocalConexionTiempoRealRecaudacionYDeudores() {
        // 1. Dinero en caja / recaudación en vivo
        RespuestaChatbotDTO respCaja = chatbotService.procesarMensaje(
                "¿cuánto dinero hay en caja?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respCaja);
        assertEquals(TipoRespuestaChatbot.TEXTO, respCaja.getTipo());
        assertTrue(respCaja.getTextoRespuesta().contains("DATOS EN VIVO DE CAJA"));
        assertTrue(respCaja.getTextoRespuesta().contains("Total Recaudado"));
        assertTrue(respCaja.getTextoRespuesta().contains("Saldo Neto"));

        // 2. Consulta de quiénes deben
        RespuestaChatbotDTO respDeudores = chatbotService.procesarMensaje(
                "¿quiénes deben o están morosos?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respDeudores);
        assertEquals(TipoRespuestaChatbot.TEXTO, respDeudores.getTipo());
        assertTrue(respDeudores.getTextoRespuesta().contains("PADRON DE DEUDORES EN TIEMPO REAL"));

        // 3. Consulta de monto por cobrar
        RespuestaChatbotDTO respMontoDeuda = chatbotService.procesarMensaje(
                "¿cuánto dinero falta cobrar?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respMontoDeuda);
        assertTrue(respMontoDeuda.getTextoRespuesta().contains("CARTERA PENDIENTE Y MOROSIDAD"));
    }

    @Test
    @DisplayName("IA Local: Generación de informes PDF en tiempo real con conexión a BD")
    public void testIALocalGeneracionInformePdfTiempoReal() {
        RespuestaChatbotDTO respInforme = chatbotService.procesarMensaje(
                "generar informe en pdf", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respInforme);
        assertEquals(TipoRespuestaChatbot.REPORTE_PDF, respInforme.getTipo());
        assertNotNull(respInforme.getArchivoGenerado());
        assertTrue(respInforme.getArchivoGenerado().exists());
        assertTrue(respInforme.getArchivoGenerado().getName().endsWith(".pdf"));
        assertTrue(respInforme.getTextoRespuesta().contains("INFORME PDF EMITIDO EN TIEMPO REAL"));
        assertTrue(respInforme.getTextoRespuesta().contains("Recaudación Efectiva"));
    }

    @Test
    @DisplayName("IA Local: Generación de planillas Excel en tiempo real con conexión a BD")
    public void testIALocalGeneracionExcelTiempoReal() {
        RespuestaChatbotDTO respExcel = chatbotService.procesarMensaje(
                "generar excel de cobranza", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respExcel);
        assertEquals(TipoRespuestaChatbot.REPORTE_EXCEL, respExcel.getTipo());
        assertNotNull(respExcel.getArchivoGenerado());
        assertTrue(respExcel.getArchivoGenerado().exists());
        assertTrue(respExcel.getArchivoGenerado().getName().endsWith(".csv"));
        assertTrue(respExcel.getTextoRespuesta().contains("PLANILLA EXCEL GENERADA EN TIEMPO REAL"));
        assertTrue(respExcel.getTextoRespuesta().contains("BOM UTF-8"));
    }

    @Test
    @DisplayName("IA Local: Actualización dinámica e inmediata ante nuevos registros en la BD")
    public void testIALocalActualizacionDinamicaConNuevosDatos() {
        // Emitir una nueva cuota en la base de datos para el departamento 402
        fachada.emitirNuevaCuota("402", 300.0, java.time.LocalDate.now().plusDays(20));

        // Preguntar a la IA por el depto 402
        RespuestaChatbotDTO respDepto = chatbotService.procesarMensaje(
                "¿cuál es el estado del depto 402?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respDepto);
        assertTrue(respDepto.getTextoRespuesta().contains("DEPARTAMENTO 402"));
        assertTrue(respDepto.getTextoRespuesta().contains("300.00"));

        // Preguntar a la IA la lista de quiénes deben
        RespuestaChatbotDTO respLista = chatbotService.procesarMensaje(
                "¿quiénes deben?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respLista);
        assertTrue(respLista.getTextoRespuesta().contains("Depto 402"));
    }

    @Test
    @DisplayName("IA Local: Respuestas de marco legal, alícuotas, normas y cálculos matemáticos")
    public void testIALocalDominioLegalYCalculos() {
        // Marco legal Ley 27157
        RespuestaChatbotDTO respLey = chatbotService.procesarMensaje(
                "¿cuál es la ley de condominios en el Perú?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respLey);
        assertTrue(respLey.getTextoRespuesta().contains("LEY 27157"));

        // Alícuota
        RespuestaChatbotDTO respAlicuota = chatbotService.procesarMensaje(
                "¿cómo se calcula la alícuota?", RolUsuario.RESIDENTE, "101"
        );
        assertNotNull(respAlicuota);
        assertTrue(respAlicuota.getTextoRespuesta().contains("ALICUOTA CONDOMINAL"));

        // Cálculo matemático
        RespuestaChatbotDTO respCalc = chatbotService.procesarMensaje(
                "¿cuánto es 200 * 12?", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respCalc);
        assertTrue(respCalc.getTextoRespuesta().contains("2400.00"));
    }

    @Test
    @DisplayName("Validación en tiempo real de datos ingresados e integración Bridge y Memento")
    public void testValidacionTiempoRealYPatronesBridgeMemento() {
        // Rechazo de DNI inválido en garita
        RespuestaChatbotDTO respDniInvalido = chatbotService.procesarMensaje(
                "registrar visita Mario dni 123 depto 101", RolUsuario.CONSERJE, "101"
        );
        assertNotNull(respDniInvalido);
        assertTrue(respDniInvalido.getTextoRespuesta().contains("Validación de Garita fallida"));

        // Rechazo de monto negativo en cobranza
        RespuestaChatbotDTO respMontoNegativo = chatbotService.procesarMensaje(
                "registrar pago depto 101 monto -50", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respMontoNegativo);
        assertTrue(respMontoNegativo.getTextoRespuesta().contains("Validación rechazada"));

        // Pago válido por departamento usando Bridge para emitir comprobante
        RespuestaChatbotDTO respPagoDepto = chatbotService.procesarMensaje(
                "registrar pago depto 101 monto 100", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respPagoDepto);
        assertEquals(TipoRespuestaChatbot.ACCION_CRUD, respPagoDepto.getTipo());
        assertTrue(respPagoDepto.getTextoRespuesta().contains("Depto 101"));

        // Consulta de validación y sincronización en vivo
        RespuestaChatbotDTO respValidar = chatbotService.procesarMensaje(
                "validar sincronizacion bd", RolUsuario.ADMINISTRADOR, "101"
        );
        assertNotNull(respValidar);
        assertTrue(respValidar.getTextoRespuesta().contains("SINCRONIZACION ACTIVA EN TIEMPO REAL"));

        // Verificación directa de Bridge en fachada
        String recibo = fachada.emitirReciboBridge("101", "Carlos", 100.0, 0.0, true, true);
        assertTrue(recibo.contains("[CANAL EMAIL]"));
        assertNotNull(fachada.getCuotaCaretaker());
    }
}
