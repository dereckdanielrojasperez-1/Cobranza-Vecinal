package com.condominio.patrones.bridge;

// Recibo detallado con desglose completo de conceptos.
public class ReciboDetallado extends ReciboCobranzaAbstraccion {

    public ReciboDetallado(CanalEmisionImplementador canal) {
        super(canal);
    }

    @Override
    public String emitir(String codigoDepartamento, String propietario, double monto, double mora) {
        double total = monto + mora;
        String titulo = "RECIBO DETALLADO DE COBRANZA - DPTO " + codigoDepartamento;
        String cuerpo = String.format("Propietario: %s | Cuota Base: S/ %.2f | Recargo Mora: S/ %.2f | Total Liquidado: S/ %.2f | Desglose contable completo auditado",
                propietario, monto, mora, total);
        return canal.enviarContenido(titulo, cuerpo, propietario);
    }
}
