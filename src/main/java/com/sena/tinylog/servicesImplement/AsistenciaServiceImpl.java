package com.sena.tinylog.servicesImplement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.dtos.AsistenciaDto;
import com.sena.tinylog.mappers.AsistenciaMapper;
import com.sena.tinylog.models.usuarios.Asistencia;
import com.sena.tinylog.models.usuarios.EstadoAsistencia;
import com.sena.tinylog.repositoryes.AsistenciaRepository;
import com.sena.tinylog.services.AsistenciaServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AsistenciaServiceImpl implements AsistenciaServices {

    private final AsistenciaRepository asistenciaRepository;
    private final AsistenciaMapper asistenciaMapper;

    @Override
    public Asistencia guardarOActualizar(AsistenciaDto request) {
        return guardarSinDuplicar(asistenciaMapper.toEntidad(request));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AsistenciaDto> listar(LocalDate fecha, Long estudianteId) {
        if (fecha != null) {
            return asistenciaMapper.toDtoList(asistenciaRepository.findByFecha(fecha));
        }
        if (estudianteId != null) {
            return asistenciaMapper.toDtoList(asistenciaRepository.findByEstudianteId(estudianteId));
        }
        return asistenciaMapper.toDtoList(asistenciaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public AsistenciaDto buscarPorId(Long id) {
        return asistenciaMapper.toDto(obtenerEntidad(id));
    }

    @Override
    public AsistenciaDto agregar(AsistenciaDto dto) {
        return asistenciaMapper.toDto(guardarSinDuplicar(asistenciaMapper.toEntidad(dto)));
    }

    @Override
    public List<AsistenciaDto> agregarLote(List<AsistenciaDto> dtos) {
        List<Asistencia> guardadas = dtos.stream()
                .map(dto -> guardarSinDuplicar(asistenciaMapper.toEntidad(dto)))
                .toList();
        return asistenciaMapper.toDtoList(guardadas);
    }

    @Override
    public AsistenciaDto editar(Long id, AsistenciaDto dto) {
        Asistencia entidad = obtenerEntidad(id);
        entidad.setEstudianteId(dto.getEstudianteId());
        entidad.setEstudianteNombre(dto.getEstudianteNombre());
        entidad.setDocenteId(dto.getDocenteId());
        entidad.setFecha(dto.getFecha());
        entidad.setEstadoEstudiante(normalizarTexto(dto.getEstadoEstudiante()));
        entidad.setEstado(convertirEstado(entidad.getEstadoEstudiante()));
        entidad.setObservacion(dto.getObservacion());
        return asistenciaMapper.toDto(asistenciaRepository.save(entidad));
    }

    @Override
    public AsistenciaDto actualizarEstado(Long id, String estadoEstudiante) {
        Asistencia entidad = obtenerEntidad(id);
        entidad.setEstadoEstudiante(normalizarTexto(estadoEstudiante));
        entidad.setEstado(convertirEstado(entidad.getEstadoEstudiante()));
        return asistenciaMapper.toDto(asistenciaRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        asistenciaRepository.delete(obtenerEntidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AsistenciaDto> generarReporte(LocalDate fechaInicio, LocalDate fechaFin) {
        return List.of();
    }

    // Si el estudiante ya tiene asistencia ese día, la actualiza en vez de insertar otra
    private Asistencia guardarSinDuplicar(Asistencia nueva) {
        nueva.setEstadoEstudiante(normalizarTexto(nueva.getEstadoEstudiante()));
        nueva.setEstado(convertirEstado(nueva.getEstadoEstudiante()));

        return asistenciaRepository
                .findByEstudianteIdAndFecha(nueva.getEstudianteId(), nueva.getFecha())
                .map(existente -> {
                    existente.setEstudianteNombre(nueva.getEstudianteNombre());
                    existente.setDocenteId(nueva.getDocenteId());
                    existente.setEstadoEstudiante(nueva.getEstadoEstudiante());
                    existente.setEstado(nueva.getEstado());
                    existente.setObservacion(nueva.getObservacion());
                    return asistenciaRepository.save(existente);
                })
                .orElseGet(() -> asistenciaRepository.save(nueva));
    }

    private Asistencia obtenerEntidad(Long id) {
        return asistenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asistencia no encontrada con ID: " + id));
    }

    private String normalizarTexto(String texto) {
        return texto == null ? null : texto.trim().toUpperCase();
    }

    // Llena también el enum cuando el texto coincide (PRESENTE, AUSENTE, TARDANZA, JUSTIFICADO)
    private EstadoAsistencia convertirEstado(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            return EstadoAsistencia.valueOf(texto);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}