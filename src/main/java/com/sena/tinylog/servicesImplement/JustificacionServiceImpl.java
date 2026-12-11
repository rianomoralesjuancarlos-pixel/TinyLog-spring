package com.sena.tinylog.servicesImplement;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.dtos.JustificacionDto;
import com.sena.tinylog.mappers.JustificacionMapper;

import com.sena.tinylog.models.Justificacion;
import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Docente;
import com.sena.tinylog.models.usuarios.Estudiantes;
import com.sena.tinylog.repositoryes.AcudienteRepository;
import com.sena.tinylog.repositoryes.DocenteRepository;
import com.sena.tinylog.repositoryes.EstudiantesRepository;
import com.sena.tinylog.repositoryes.JustificacionRepository;
import com.sena.tinylog.services.JustificacionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JustificacionServiceImpl implements JustificacionService {

    private final JustificacionRepository justificacionRepository;
    private final AcudienteRepository acudienteRepository;
    private final EstudiantesRepository estudianteRepository;
    private final DocenteRepository docenteRepository;
    private final JustificacionMapper justificacionMapper;

    @Override
    @Transactional
    public JustificacionDto crearJustificacion(JustificacionDto dto) {
        if (dto == null || dto.getAcudienteId() == null) {
            throw new IllegalArgumentException("El id del acudiente es obligatorio.");
        }
        if (dto.getEstudianteId() == null) {
            throw new IllegalArgumentException("El id del estudiante es obligatorio.");
        }
        if (dto.getDocenteId() == null) {
            throw new IllegalArgumentException("El id del docente es obligatorio.");
        }
        if (dto.getFechaAusencia() == null) {
            throw new IllegalArgumentException("La fecha de ausencia es obligatoria.");
        }

        Acudiente acudiente = acudienteRepository.findById(dto.getAcudienteId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un acudiente con id: " + dto.getAcudienteId()));

        Estudiantes estudiante = estudianteRepository.findById(dto.getEstudianteId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un estudiante con id: " + dto.getEstudianteId()));

        if (estudiante.getAcudiente() == null
                || !estudiante.getAcudiente().getId().equals(acudiente.getId())) {
            throw new IllegalArgumentException(
                    "El estudiante no pertenece al acudiente autenticado.");
        }

        Docente docente = docenteRepository.findById(dto.getDocenteId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un docente con id: " + dto.getDocenteId()));

        if (estudiante.getDocente() == null) {
            throw new IllegalArgumentException(
                    "El estudiante no tiene un docente responsable asignado.");
        }
        if (!estudiante.getDocente().getId().equals(docente.getId())) {
            throw new IllegalArgumentException(
                    "El docente seleccionado no corresponde al curso del estudiante.");
        }

        Justificacion justificacion = justificacionMapper.toEntity(dto, acudiente, estudiante, docente);
        justificacion.setEstado("PENDIENTE");
        justificacion.setFechaCreacion(LocalDateTime.now());

        Justificacion guardada = justificacionRepository.save(justificacion);
        return mapearConNombres(guardada);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JustificacionDto> listarPorAcudiente(Long acudienteId) {
        if (acudienteId == null) {
            throw new IllegalArgumentException("El id del acudiente es obligatorio.");
        }
        List<Justificacion> lista = justificacionRepository.findByAcudienteId(acudienteId);
        List<JustificacionDto> resultado = new ArrayList<>();
        for (Justificacion j : lista) {
            resultado.add(mapearConNombres(j));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public List<JustificacionDto> listarPorDocente(Long docenteId) {
        if (docenteId == null) {
            throw new IllegalArgumentException("El id del docente es obligatorio.");
        }
        docenteRepository.findById(docenteId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un docente con id: " + docenteId));
        List<Justificacion> lista = justificacionRepository.findByDocenteId(docenteId);
        List<JustificacionDto> resultado = new ArrayList<>();
        for (Justificacion j : lista) {
            resultado.add(mapearConNombres(j));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public List<JustificacionDto> listarTodas() {
        List<Justificacion> lista = justificacionRepository.findAll();
        List<JustificacionDto> resultado = new ArrayList<>();
        for (Justificacion j : lista) {
            resultado.add(mapearConNombres(j));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public JustificacionDto obtenerPorId(Long id) {
        Justificacion justificacion = justificacionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Justificación no encontrada con id: " + id));
        return mapearConNombres(justificacion);
    }

    @Override
    @Transactional
    public JustificacionDto aprobarJustificacion(JustificacionDto dto) {
        if (dto == null || dto.getId() == null) {
            throw new IllegalArgumentException("El id de la justificación es obligatorio.");
        }
        if (dto.getDocenteId() == null) {
            throw new IllegalArgumentException("El id del docente es obligatorio para aprobar.");
        }

        Docente docente = docenteRepository.findById(dto.getDocenteId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un docente con id: " + dto.getDocenteId()));

        Justificacion justificacion = justificacionRepository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Justificación no encontrada con id: " + dto.getId()));

        if (justificacion.getDocente() != null
                && !justificacion.getDocente().getId().equals(docente.getId())) {
            throw new IllegalArgumentException(
                    "Solo el docente responsable puede aprobar esta justificación.");
        }

        if (!"PENDIENTE".equalsIgnoreCase(justificacion.getEstado())) {
            throw new IllegalStateException(
                    "Solo se pueden aprobar justificaciones en estado PENDIENTE.");
        }

        justificacion.setEstado("APROBADO");
        justificacion.setDocente(docente);
        justificacion.setFechaRevision(LocalDateTime.now());

        Justificacion actualizada = justificacionRepository.save(justificacion);
        return mapearConNombres(actualizada);
    }

    private JustificacionDto mapearConNombres(Justificacion j) {
        JustificacionDto dto = justificacionMapper.toDTO(j);

        if (j.getAcudiente() != null) {
            String nomAcu = j.getAcudiente().getNom() != null ? j.getAcudiente().getNom() : "";
            String apeAcu = j.getAcudiente().getApe() != null ? j.getAcudiente().getApe() : "";
            dto.setNombreAcudiente((nomAcu + " " + apeAcu).trim());
        }

        if (j.getEstudiante() != null) {
            Estudiantes est = j.getEstudiante();
            String nomEst = est.getNombre() != null ? est.getNombre() : "";
            String apeEst = est.getApellido() != null ? est.getApellido() : "";
            dto.setNombreEstudiante((nomEst + " " + apeEst).trim());
            String nivel = est.getNivel() != null ? est.getNivel().trim() : "";
            String salon = est.getSalon() != null ? est.getSalon().trim() : "";
            dto.setCurso((nivel + (!nivel.isEmpty() && !salon.isEmpty() ? " · " : "") + salon).trim());
        }

        if (j.getDocente() != null) {
            String nomDoc = j.getDocente().getNom() != null ? j.getDocente().getNom() : "";
            String apeDoc = j.getDocente().getApe() != null ? j.getDocente().getApe() : "";
            dto.setNombreDocente((nomDoc + " " + apeDoc).trim());
        }

        return dto;
    }
}