package com.condominio.patrones.bridge;

// Abstracción Bridge que desacopla el recibo del canal de emisión.
public abstract class ReciboCobranzaAbstraccion {

    protected final CanalEmisionImplementador canal;

    protected ReciboCobranzaAbstraccion(CanalEmisionImplementador canal) {
        if (canal == null) {
            throw new IllegalArgumentException("El canal de emisión no puede ser nulo.");
        }
        this.canal = canal;
    }

    public abstract String emitir(String codigoDepartamento, String propietario, double monto, double mora);

    public CanalEmisionImplementador getCanal() {
        return canal;
    }
}
