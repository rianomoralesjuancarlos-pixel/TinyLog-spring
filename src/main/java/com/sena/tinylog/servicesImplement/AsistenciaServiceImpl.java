package com.sena.tinylog.servicesImplement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.dtos.AsistenciaDto;
import com.sena.tinylog.dtos.RegistroAsistenciaRequest;
import com.sena.tinylog.dtos.ReporteAsistenciaDto;
import com.sena.tinylog.mappers.AsistenciaMapper;
import com.sena.tinylog.models.usuarios.Asistencia;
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
        Asistencia asistencia = obtenerEntidad(id);
        return asistenciaMapper.toDto(asistencia);
    }

    @Override
    public AsistenciaDto agregar(AsistenciaDto dto) {
        Asistencia entidad = asistenciaMapper.toEntidad(dto);
        if (entidad.getEstadoEstudiante() != null) {
            entidad.setEstadoEstudiante(normalizarTexto(entidad.getEstadoEstudiante()));
        }
        Asistencia guardada = asistenciaRepository.save(entidad);
        return asistenciaMapper.toDto(guardada);
    }

    @Override
    public List<AsistenciaDto> agregarLote(List<AsistenciaDto> dtos) {
        List<Asistencia> entidades = dtos.stream()
                .map(dto -> {
                    Asistencia entidad = asistenciaMapper.toEntidad(dto);
                    if (entidad.getEstadoEstudiante() != null) {
                        entidad.setEstadoEstudiante(normalizarTexto(entidad.getEstadoEstudiante()));
                    }
                    return entidad;
                })
                .toList();
        return asistenciaMapper.toDtoList(asistenciaRepository.saveAll(entidades));
    }

    @Override
    public AsistenciaDto editar(Long id, AsistenciaDto dto) {
        Asistencia entidad = obtenerEntidad(id);
        entidad.setEstudianteId(dto.getEstudianteId());
        entidad.setEstudianteNombre(dto.getEstudianteNombre());
        entidad.setDocenteId(dto.getDocenteId());
        entidad.setFecha(dto.getFecha());
        entidad.setEstadoEstudiante(normalizarTexto(dto.getEstadoEstudiante()));
        entidad.setObservacion(dto.getObservacion());
        return asistenciaMapper.toDto(asistenciaRepository.save(entidad));
    }

    @Override
    public AsistenciaDto actualizarEstado(Long id, String estadoEstudiante) {
        Asistencia entidad = obtenerEntidad(id);
        entidad.setEstadoEstudiante(normalizarTexto(estadoEstudiante));
        return asistenciaMapper.toDto(asistenciaRepository.save(entidad));
    }

    @Override
    public void eliminar(Long id) {
        Asistencia entidad = obtenerEntidad(id);
        asistenciaRepository.delete(entidad);
    }

    private Asistencia obtenerEntidad(Long id) {
        return asistenciaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asistencia no encontrada con ID: " + id));
    }
}