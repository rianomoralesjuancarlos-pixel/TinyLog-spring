package com.sena.tinylog.servicesImplement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.dtos.RegistroAsistenciaRequest;
import com.sena.tinylog.dtos.ReporteAsistenciaDto;
import com.sena.tinylog.models.usuarios.Asistencia;
import com.sena.tinylog.models.usuarios.EstadoAsistencia;
import com.sena.tinylog.repositoryes.AsistenciaRepository;
import com.sena.tinylog.services.AsistenciaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AsistenciaServiceImpl implements AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;

    @Override
    @Transactional
    public Asistencia guardarOActualizar(RegistroAsistenciaRequest request) {
        Asistencia asistencia = asistenciaRepository
                .findByEstudianteIdAndFecha(request.estudianteId(), request.fecha())
                .orElseGet(Asistencia::new);

        asistencia.setEstudianteId(request.estudianteId());
        asistencia.setEstudianteNombre(request.estudianteNombre());
        asistencia.setDocenteId(request.docenteId());
        asistencia.setFecha(request.fecha());

        asistencia.setEstadoEstudiante(request.estadoEstudiante().trim().toUpperCase());

        asistencia.setEstado(request.estado());

        asistencia.setObservacion(request.observacion());

        return asistenciaRepository.save(asistencia);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Asistencia> listarPorFecha(LocalDate fecha) {
        return asistenciaRepository.findByFechaOrderByEstudianteNombreAsc(fecha);
    }

    @Override
    @Transactional(readOnly = true)
    public ReporteAsistenciaDto generarReporte(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("La fecha final no puede ser anterior a la fecha inicial.");
        }

        List<Asistencia> registros = asistenciaRepository
                .findByFechaBetweenOrderByFechaAscEstudianteNombreAsc(fechaInicio, fechaFin);


        long presentes = asistenciaRepository.countByFechaBetweenAndEstadoEstudiante(
                fechaInicio, fechaFin, "PRESENTE");
        long ausentes = asistenciaRepository.countByFechaBetweenAndEstadoEstudiante(
                fechaInicio, fechaFin, "AUSENTE");
        long tardanzas = asistenciaRepository.countByFechaBetweenAndEstadoEstudiante(
                fechaInicio, fechaFin, "TARDANZA");

        long presentes = asistenciaRepository.countByFechaBetweenAndEstado(
                fechaInicio, fechaFin, EstadoAsistencia.PRESENTE);
        long ausentes = asistenciaRepository.countByFechaBetweenAndEstado(
                fechaInicio, fechaFin, EstadoAsistencia.AUSENTE);
        long tardanzas = asistenciaRepository.countByFechaBetweenAndEstado(
                fechaInicio, fechaFin, EstadoAsistencia.TARDANZA);
        long justificados = asistenciaRepository.countByFechaBetweenAndEstado(
                fechaInicio, fechaFin, EstadoAsistencia.JUSTIFICADO);


        return new ReporteAsistenciaDto(
                fechaInicio,
                fechaFin,
                registros.size(),
                presentes,
                ausentes,
                tardanzas,
                justificados,
                registros
        );
    }
}