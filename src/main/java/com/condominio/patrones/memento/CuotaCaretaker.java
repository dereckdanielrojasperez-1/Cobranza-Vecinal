package com.condominio.patrones.memento;

import java.util.Stack;

// Custodio de la pila de snapshots sin acceder a su estado interno.
public class CuotaCaretaker {

    private final Stack<CuotaMemento> historial = new Stack<>();

    public void guardarEstado(CuotaMemento memento) {
        if (memento != null) {
            historial.push(memento);
        }
    }

    public CuotaMemento deshacer() {
        if (historial.isEmpty()) {
            return null;
        }
        return historial.pop();
    }

    public boolean puedeDeshacer() {
        return !historial.isEmpty();
    }

    public int getCantidadEstados() {
        return historial.size();
    }

    public void limpiar() {
        historial.clear();
    }
}
