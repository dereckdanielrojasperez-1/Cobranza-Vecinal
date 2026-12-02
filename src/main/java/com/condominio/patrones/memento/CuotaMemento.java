package com.condominio.patrones.memento;

import java.time.LocalDateTime;

// Snapshot inmutable del estado de una cuota (Patrón Memento).
public final class CuotaMemento {

    private final Long id;
    private final double saldoPendiente;
    private final String estado;
    private final LocalDateTime fechaModificacion;

    public CuotaMemento(Long id, double saldoPendiente, String estado, LocalDateTime fechaModificacion) {
        this.id = id;
        this.saldoPendiente = saldoPendiente;
        this.estado = estado;
        this.fechaModificacion = (fechaModificacion != null) ? fechaModificacion : LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public double getSaldoPendiente() {
        return saldoPendiente;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }
}
