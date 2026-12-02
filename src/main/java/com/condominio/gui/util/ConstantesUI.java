package com.condominio.gui.util;

import com.condominio.configuracion.ConstantesSistema;

// Constantes de presentación para la interfaz de Cobranza Vecinal.
public final class ConstantesUI {

    private ConstantesUI() {
    }

    public static final String VERSION = ConstantesSistema.VERSION;
    public static final String FONDO_RESERVA_DEFECTO = "S/ 15,000.00";
    public static boolean ANIMACIONES_ACTIVAS = true;
    public static final String ESTADO_SISTEMA_BADGE = "Sistema Operativo | En Línea";
    public static final String ESTADO_FOOTER = "Servidor Local | BD Operativa | Sincronización en Tiempo Real";
    public static final String VERSION_FOOTER = VERSION + " | Edición Corporativa";
    public static final String TITULO_APLICACION = ConstantesSistema.TITULO_APLICACION;
    public static final String SUBTITULO_APLICACION = ConstantesSistema.SUBTITULO_APLICACION;

    public static final String MENSAJE_ACERCA_DE = TITULO_APLICACION + " " + VERSION + "\n\n"
            + SUBTITULO_APLICACION + "\n\n"
            + "Plataforma integral para administración de condominios:\n"
            + "- Facturación masiva y control de cuotas ordinarias y extraordinarias.\n"
            + "- Monitoreo de recaudación, saldos deudores y morosidad vecinal.\n"
            + "- Registro de propietarios, inquilinos, torres e inmuebles.\n"
            + "- Control de accesos en garita, incidencias y reservas de áreas comunes.\n"
            + "- Asistente virtual conectado a base de datos en tiempo real.\n"
            + "- Emisión de estados de cuenta, comprobantes PDF y exportaciones CSV.";
}
