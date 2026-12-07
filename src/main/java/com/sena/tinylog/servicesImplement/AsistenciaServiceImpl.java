package com.sena.tinylog.servicesImplement;

<<<<<<< HEAD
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
<<<<<<< HEAD
    private final AsistenciaMapper asistenciaMapper;
=======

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
>>>>>>> 00d99e9ee5f9be39732f35d21d38d9b31080ba9a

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

<<<<<<< HEAD
    @Override
    public AsistenciaDto agregar(AsistenciaDto dto) {
        Asistencia entidad = asistenciaMapper.toEntidad(dto);
        Asistencia guardada = asistenciaRepository.save(entidad);
        return asistenciaMapper.toDto(guardada);
    }

    @Override
    public List<AsistenciaDto> agregarLote(List<AsistenciaDto> dtos) {
        List<Asistencia> entidades = dtos.stream()
                .map(asistenciaMapper::toEntidad)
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
        entidad.setEstadoEstudiante(dto.getEstadoEstudiante());
        entidad.setObservacion(dto.getObservacion());
        return asistenciaMapper.toDto(asistenciaRepository.save(entidad));
    }

    @Override
    public AsistenciaDto actualizarEstado(Long id, String estadoEstudiante) {
        Asistencia entidad = obtenerEntidad(id);
        entidad.setEstadoEstudiante(estadoEstudiante);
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
=======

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
>>>>>>> 00d99e9ee5f9be39732f35d21d38d9b31080ba9a
    }
=======
public class AsistenciaServiceImpl  {
>>>>>>> 62a34f716f2c06d13a2de3cf348ff67088a16082
}