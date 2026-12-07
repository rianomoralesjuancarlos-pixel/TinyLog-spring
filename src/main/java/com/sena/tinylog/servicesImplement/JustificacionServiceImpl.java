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
import com.sena.tinylog.repositoryes.AcudienteRepository;
import com.sena.tinylog.repositoryes.DocenteRepository;
import com.sena.tinylog.repositoryes.JustificacionRepository;
import com.sena.tinylog.services.JustificacionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JustificacionServiceImpl implements JustificacionService {

    private final JustificacionRepository justificacionRepository;
    private final AcudienteRepository acudienteRepository;
    private final DocenteRepository docenteRepository;
    private final JustificacionMapper justificacionMapper;

    @Override
    @Transactional
    public JustificacionDto crearJustificacion(JustificacionDto dto) {
        if (dto == null || dto.getAcudienteId() == null) {
            throw new IllegalArgumentException("El id del acudiente es obligatorio.");
        }

        Acudiente acudiente = acudienteRepository.findById(dto.getAcudienteId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un acudiente con id: " + dto.getAcudienteId()));

        Justificacion justificacion = justificacionMapper.toEntity(dto, acudiente, null);
        justificacion.setEstado("PENDIENTE");
        justificacion.setFechaCreacion(LocalDateTime.now());

        Justificacion guardada = justificacionRepository.save(justificacion);
        return justificacionMapper.toDTO(guardada);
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
            resultado.add(justificacionMapper.toDTO(j));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public List<JustificacionDto> listarTodas() {
        List<Justificacion> lista = justificacionRepository.findAll();
        List<JustificacionDto> resultado = new ArrayList<>();
        for (Justificacion j : lista) {
            resultado.add(justificacionMapper.toDTO(j));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public JustificacionDto obtenerPorId(Long id) {
        Justificacion justificacion = justificacionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Justificación no encontrada con id: " + id));
        return justificacionMapper.toDTO(justificacion);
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

        if (!"PENDIENTE".equalsIgnoreCase(justificacion.getEstado())) {
            throw new IllegalStateException(
                    "Solo se pueden aprobar justificaciones en estado PENDIENTE.");
        }

        justificacion.setEstado("APROBADO");
        justificacion.setDocente(docente);
        justificacion.setFechaRevision(LocalDateTime.now());

        Justificacion actualizada = justificacionRepository.save(justificacion);
        JustificacionDto respuesta = justificacionMapper.toDTO(actualizada);

        if (actualizada.getAcudiente() != null) {
            String nomAcu = actualizada.getAcudiente().getNom() != null ? actualizada.getAcudiente().getNom() : "";
            String apeAcu = actualizada.getAcudiente().getApe() != null ? actualizada.getAcudiente().getApe() : "";
            respuesta.setNombreAcudiente((nomAcu + " " + apeAcu).trim());
        }

        String nomDoc = docente.getNom() != null ? docente.getNom() : "";
        String apeDoc = docente.getApe() != null ? docente.getApe() : "";
        respuesta.setNombreDocente((nomDoc + " " + apeDoc).trim());

        return respuesta;
    }
}