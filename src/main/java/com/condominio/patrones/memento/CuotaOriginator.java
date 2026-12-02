package com.condominio.patrones.memento;

import java.time.LocalDateTime;

// Originador Memento que genera y restaura snapshots de cuota.
public class CuotaOriginator {

    private Long id;
    private double saldoPendiente;
    private String estado;
    private LocalDateTime fechaModificacion;

    public CuotaOriginator(Long id, double saldoPendiente, String estado) {
        this.id = id;
        this.saldoPendiente = saldoPendiente;
        this.estado = estado;
        this.fechaModificacion = LocalDateTime.now();
    }

    public CuotaMemento crearMemento() {
        return new CuotaMemento(id, saldoPendiente, estado, fechaModificacion);
    }

    public void restaurar(CuotaMemento memento) {
        if (memento == null) {
            throw new IllegalArgumentException("No se puede restaurar a partir de un memento nulo.");
        }
        this.id = memento.getId();
        this.saldoPendiente = memento.getSaldoPendiente();
        this.estado = memento.getEstado();
        this.fechaModificacion = memento.getFechaModificacion();
    }

    public void registrarPago(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a pagar debe ser positivo.");
        }
        this.saldoPendiente = Math.max(0.0, this.saldoPendiente - monto);
        this.estado = (this.saldoPendiente == 0.0) ? "PAGADO" : "PARCIAL";
        this.fechaModificacion = LocalDateTime.now();
    }

    public void aplicarMora(double recargo) {
        if (recargo > 0) {
            this.saldoPendiente += recargo;
            this.estado = "VENCIDO";
            this.fechaModificacion = LocalDateTime.now();
        }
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
