package com.condominio.patrones;

import com.condominio.patrones.memento.CuotaCaretaker;
import com.condominio.patrones.memento.CuotaMemento;
import com.condominio.patrones.memento.CuotaOriginator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MementoTest {

    @Test
    @DisplayName("Debe capturar snapshot del estado de la cuota y restaurarlo fielmente tras modificaciones")
    public void debeCapturarSnapshotYRestaurarFielmente() {
        CuotaOriginator cuota = new CuotaOriginator(10L, 250.0, "PENDIENTE");
        CuotaMemento snapshotInicial = cuota.crearMemento();

        assertNotNull(snapshotInicial);
        assertEquals(10L, snapshotInicial.getId());
        assertEquals(250.0, snapshotInicial.getSaldoPendiente(), 0.001);
        assertEquals("PENDIENTE", snapshotInicial.getEstado());
        assertNotNull(snapshotInicial.getFechaModificacion());

        // Modificamos el estado registrando un abono parcial
        cuota.registrarPago(100.0);
        assertEquals(150.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("PARCIAL", cuota.getEstado());

        // Aplicamos recargo por mora
        cuota.aplicarMora(25.0);
        assertEquals(175.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("VENCIDO", cuota.getEstado());

        // Restauramos al snapshot original
        cuota.restaurar(snapshotInicial);
        assertEquals(250.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("PENDIENTE", cuota.getEstado());
    }

    @Test
    @DisplayName("Debe gestionar pila de historial secuencial mediante CuotaCaretaker")
    public void debeManejarPilaHistorialConCaretaker() {
        CuotaOriginator cuota = new CuotaOriginator(25L, 300.0, "PENDIENTE");
        CuotaCaretaker caretaker = new CuotaCaretaker();

        // Estado 0 guardado
        caretaker.guardarEstado(cuota.crearMemento());
        assertEquals(1, caretaker.getCantidadEstados());

        // Estado 1: Abono de 100
        cuota.registrarPago(100.0);
        caretaker.guardarEstado(cuota.crearMemento());
        assertEquals(2, caretaker.getCantidadEstados());
        assertEquals(200.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("PARCIAL", cuota.getEstado());

        // Estado 2: Cancelación total
        cuota.registrarPago(200.0);
        assertEquals(0.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("PAGADO", cuota.getEstado());

        // Primer Undo: Retorna a Estado 1 (saldo 200, PARCIAL)
        CuotaMemento prev1 = caretaker.deshacer();
        assertNotNull(prev1);
        cuota.restaurar(prev1);
        assertEquals(200.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("PARCIAL", cuota.getEstado());

        // Segundo Undo: Retorna a Estado 0 (saldo 300, PENDIENTE)
        CuotaMemento prev0 = caretaker.deshacer();
        assertNotNull(prev0);
        cuota.restaurar(prev0);
        assertEquals(300.0, cuota.getSaldoPendiente(), 0.001);
        assertEquals("PENDIENTE", cuota.getEstado());

        // Tercer Undo en pila vacía: Retorna null y preserva estabilidad
        assertFalse(caretaker.puedeDeshacer());
        assertNull(caretaker.deshacer());
    }

    @Test
    @DisplayName("Debe garantizar la inmutabilidad de CuotaMemento ante alteraciones del Originator")
    public void debeGarantizarInmutabilidadDeCuotaMemento() {
        CuotaOriginator cuota = new CuotaOriginator(50L, 500.0, "PENDIENTE");
        CuotaMemento snapshot = cuota.crearMemento();

        cuota.registrarPago(500.0);
        cuota.aplicarMora(50.0);

        // Los valores internos del snapshot se mantienen inmutables
        assertEquals(500.0, snapshot.getSaldoPendiente(), 0.001);
        assertEquals("PENDIENTE", snapshot.getEstado());
        assertEquals(50L, snapshot.getId());
    }

    @Test
    @DisplayName("Debe rechazar la restauración si el memento proporcionado es nulo")
    public void debeRechazarRestauracionConMementoNulo() {
        CuotaOriginator cuota = new CuotaOriginator(1L, 100.0, "PENDIENTE");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            cuota.restaurar(null);
        });
        assertTrue(ex.getMessage().contains("No se puede restaurar a partir de un memento nulo"));
    }
}
