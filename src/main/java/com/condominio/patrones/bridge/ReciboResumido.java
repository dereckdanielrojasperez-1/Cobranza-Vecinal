package com.condominio.patrones.bridge;

// Recibo resumido ejecutivo para avisos rápidos.
public class ReciboResumido extends ReciboCobranzaAbstraccion {

    public ReciboResumido(CanalEmisionImplementador canal) {
        super(canal);
    }

    @Override
    public String emitir(String codigoDepartamento, String propietario, double monto, double mora) {
        double total = monto + mora;
        String titulo = "AVISO RESUMIDO DE PAGO - DPTO " + codigoDepartamento;
        String cuerpo = String.format("Total a pagar: S/ %.2f (Base S/ %.2f + Mora S/ %.2f)",
                total, monto, mora);
        return canal.enviarContenido(titulo, cuerpo, propietario);
    }
}
