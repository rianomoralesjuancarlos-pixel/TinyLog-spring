package com.sena.tinylog.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.dtos.EstudianteDtoResponse;
import com.sena.tinylog.dtos.EstudiantesDto;
import com.sena.tinylog.mappers.EstudiantesMapper;
import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Docente;
import com.sena.tinylog.models.usuarios.Estudiantes;
import com.sena.tinylog.repositoryes.AcudienteRepository;
import com.sena.tinylog.repositoryes.DocenteRepository;
import com.sena.tinylog.repositoryes.EstudiantesRepository;
import com.sena.tinylog.services.EstudiantesServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EstudiantesServiceImpl implements EstudiantesServices{

    private final EstudiantesRepository estudiantesRepository;
    private final AcudienteRepository acudienteRepository;
    private final DocenteRepository docenteRepository;
    private final EstudiantesMapper estudiantesMapper;

    @Override
    public EstudianteDtoResponse guardar(EstudiantesDto dto) {
        Acudiente acudiente = buscarAcudienteOrThrow(dto.getAcudienteId());
        Docente docente = buscarDocenteSiExiste(dto.getDocenteId());

        Estudiantes estudiante = estudiantesMapper.toEntity(dto);
        estudiante.setAcudiente(acudiente);
        estudiante.setDocente(docente);

        Estudiantes guardado = estudiantesRepository.save(estudiante);
        return estudiantesMapper.toDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstudianteDtoResponse> listarTodos() {
        return estudiantesRepository.findAll()
                .stream()
                .map(estudiantesMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EstudianteDtoResponse buscarPorId(Long id) {
        Estudiantes estudiante = buscarEstudianteOrThrow(id);
        return estudiantesMapper.toDto(estudiante);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstudianteDtoResponse> listarPorAcudiente(Long acudienteId) {
        buscarAcudienteOrThrow(acudienteId);
        return estudiantesRepository.findByAcudienteId(acudienteId)
                .stream()
                .map(estudiantesMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstudianteDtoResponse> listarPorDocente(Long docenteId) {
        buscarDocenteSiExiste(docenteId);
        return estudiantesRepository.findByDocenteId(docenteId)
                .stream()
                .map(estudiantesMapper::toDto)
                .toList();
    }

    @Override
    public EstudianteDtoResponse actualizar(Long id, EstudiantesDto dto) {
        Estudiantes existente = buscarEstudianteOrThrow(id);
        Acudiente acudiente = buscarAcudienteOrThrow(dto.getAcudienteId());
        Docente docente = buscarDocenteSiExiste(dto.getDocenteId());

        existente.setNombre(dto.getNombre());
        existente.setApellido(dto.getApellido());
        existente.setFechaNacimiento(dto.getFechaNacimiento());
        existente.setNivel(dto.getNivel());
        existente.setSalon(dto.getSalon());
        existente.setObservaciones(dto.getObservaciones());
        existente.setAcudiente(acudiente);
        existente.setDocente(docente);

        Estudiantes actualizado = estudiantesRepository.save(existente);
        return estudiantesMapper.toDto(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Estudiantes estudiante = buscarEstudianteOrThrow(id);
        estudiantesRepository.delete(estudiante);
    }

    private Estudiantes buscarEstudianteOrThrow(Long id) {
        return estudiantesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
    }

    private Docente buscarDocenteSiExiste(Long docenteId) {
        if (docenteId == null) return null;
        return docenteRepository.findById(docenteId)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado con ID: " + docenteId));
    }

    private Acudiente buscarAcudienteOrThrow(Long acudienteId) {
        return acudienteRepository.findById(acudienteId)
                .orElseThrow(() -> new RuntimeException("Acudiente no encontrado con ID: " + acudienteId));
    }
}