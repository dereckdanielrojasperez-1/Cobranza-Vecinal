package com.condominio.patrones.facade;

import com.condominio.dto.CuotaDTO;
import com.condominio.modelo.inmuebles.Departamento;
import com.condominio.modelo.personas.Visita;
import com.condominio.repositorio.DepartamentoRepositorio;
import com.condominio.repositorio.VisitaRepositorio;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

// Auxiliar para siembra de datos de contingencia y visitas (GRASP Fabricación Pura).
public final class CobranzaFachadaSemillaHelper {

    private CobranzaFachadaSemillaHelper() {
    }

    public static void inicializarCuotasFallback(List<CuotaDTO> cuotasFallback) {
        if (cuotasFallback.isEmpty()) {
            cuotasFallback.add(CuotaDTO.builder().idCuota(1L).numeroDepartamento("101").montoBase(250.0).montoFinal(250.0).estado("PENDIENTE").fechaVencimiento(LocalDate.now().plusDays(10).toString()).build());
            cuotasFallback.add(CuotaDTO.builder().idCuota(2L).numeroDepartamento("102").montoBase(180.0).montoFinal(180.0).estado("PAGADO").fechaVencimiento(LocalDate.now().minusDays(5).toString()).build());
            cuotasFallback.add(CuotaDTO.builder().idCuota(3L).numeroDepartamento("201").montoBase(320.0).montoFinal(160.0).estado("PARCIAL").fechaVencimiento(LocalDate.now().plusDays(5).toString()).build());
            cuotasFallback.add(CuotaDTO.builder().idCuota(4L).numeroDepartamento("202").montoBase(280.0).montoFinal(280.0).estado("PENDIENTE").fechaVencimiento(LocalDate.now().plusDays(12).toString()).build());
            cuotasFallback.add(CuotaDTO.builder().idCuota(5L).numeroDepartamento("301").montoBase(350.0).montoFinal(350.0).estado("PAGADO").fechaVencimiento(LocalDate.now().minusDays(2).toString()).build());
        }
    }

    public static Departamento buscarDepartamentoPorNumero(DepartamentoRepositorio deptoRepo, String numero) {
        if (numero == null) return null;
        String numLimpio = numero.replace("Depto", "").trim();
        if (deptoRepo != null) {
            try {
                return deptoRepo.findByNumero(numLimpio).orElse(null);
            } catch (Exception ignored) {}
        }
        return null;
    }

    public static void sembrarVisitasEnRepositorio(VisitaRepositorio visitaRepo, DepartamentoRepositorio deptoRepo) {
        if (visitaRepo == null) return;
        Departamento d101 = buscarDepartamentoPorNumero(deptoRepo, "101");
        Departamento d201 = buscarDepartamentoPorNumero(deptoRepo, "201");
        Departamento d102 = buscarDepartamentoPorNumero(deptoRepo, "102");
        Departamento d202 = buscarDepartamentoPorNumero(deptoRepo, "202");
        Departamento d301 = buscarDepartamentoPorNumero(deptoRepo, "301");

        visitaRepo.save(Visita.builder()
                .nombre("Mario Ramos Paredes").dni("45892134").departamento(d101).motivo("Visita Familiar")
                .fechaIngreso(LocalDateTime.now().minusHours(2).minusMinutes(15)).fechaSalida(null).build());

        visitaRepo.save(Visita.builder()
                .nombre("Courier Express (Luis Vega)").dni("71239845").departamento(d201).motivo("Delivery / Encomienda")
                .fechaIngreso(LocalDateTime.now().minusMinutes(45)).fechaSalida(LocalDateTime.now().minusMinutes(35)).build());

        visitaRepo.save(Visita.builder()
                .nombre("Sodimac Servicios (Jorge Silva)").dni("08765432").departamento(d301).motivo("Mantenimiento Eléctrico")
                .fechaIngreso(LocalDateTime.now().minusHours(3)).fechaSalida(null).build());

        visitaRepo.save(Visita.builder()
                .nombre("Patricia Delgado Ríos").dni("44332211").departamento(d102).motivo("Visita Amical")
                .fechaIngreso(LocalDateTime.now().minusDays(1).withHour(18).withMinute(30))
                .fechaSalida(LocalDateTime.now().minusDays(1).withHour(21).withMinute(0)).build());

        visitaRepo.save(Visita.builder()
                .nombre("Cálidda Gas Natural (Raúl Cruz)").dni("10987654").departamento(d202).motivo("Inspección Técnica Periódica")
                .fechaIngreso(LocalDateTime.now().minusMinutes(50)).fechaSalida(null).build());

        visitaRepo.save(Visita.builder()
                .nombre("Farmacia delivery (Carlos Quispe)").dni("60124589").departamento(d101).motivo("Entrega de Medicamentos")
                .fechaIngreso(LocalDateTime.now().minusMinutes(25)).fechaSalida(LocalDateTime.now().minusMinutes(10)).build());
    }

    public static void sembrarVisitasMemoria(List<Visita> visitasMemoria, DepartamentoRepositorio deptoRepo) {
        if (!visitasMemoria.isEmpty()) return;
        Departamento d101 = buscarDepartamentoPorNumero(deptoRepo, "101");
        Departamento d201 = buscarDepartamentoPorNumero(deptoRepo, "201");
        Departamento d102 = buscarDepartamentoPorNumero(deptoRepo, "102");
        Departamento d202 = buscarDepartamentoPorNumero(deptoRepo, "202");
        Departamento d301 = buscarDepartamentoPorNumero(deptoRepo, "301");

        visitasMemoria.add(Visita.builder().id(1L).nombre("Mario Ramos Paredes").dni("45892134").departamento(d101).motivo("Visita Familiar")
                .fechaIngreso(LocalDateTime.now().minusHours(2).minusMinutes(15)).fechaSalida(null).build());

        visitasMemoria.add(Visita.builder().id(2L).nombre("Courier Express (Luis Vega)").dni("71239845").departamento(d201).motivo("Delivery / Encomienda")
                .fechaIngreso(LocalDateTime.now().minusMinutes(45)).fechaSalida(LocalDateTime.now().minusMinutes(35)).build());

        visitasMemoria.add(Visita.builder().id(3L).nombre("Sodimac Servicios (Jorge Silva)").dni("08765432").departamento(d301).motivo("Mantenimiento Eléctrico")
                .fechaIngreso(LocalDateTime.now().minusHours(3)).fechaSalida(null).build());

        visitasMemoria.add(Visita.builder().id(4L).nombre("Patricia Delgado Ríos").dni("44332211").departamento(d102).motivo("Visita Amical")
                .fechaIngreso(LocalDateTime.now().minusDays(1).withHour(18).withMinute(30))
                .fechaSalida(LocalDateTime.now().minusDays(1).withHour(21).withMinute(0)).build());

        visitasMemoria.add(Visita.builder().id(5L).nombre("Cálidda Gas Natural (Raúl Cruz)").dni("10987654").departamento(d202).motivo("Inspección Técnica Periódica")
                .fechaIngreso(LocalDateTime.now().minusMinutes(50)).fechaSalida(null).build());

        visitasMemoria.add(Visita.builder().id(6L).nombre("Farmacia delivery (Carlos Quispe)").dni("60124589").departamento(d101).motivo("Entrega de Medicamentos")
                .fechaIngreso(LocalDateTime.now().minusMinutes(25)).fechaSalida(LocalDateTime.now().minusMinutes(10)).build());
    }
}
