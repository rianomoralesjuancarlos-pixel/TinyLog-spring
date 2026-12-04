package com.sena.tinylog.servicesImplement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.sena.tinylog.dtos.RegistroDeDatosDto;
import com.sena.tinylog.dtos.RegistroDeDatosDtoResponse;
import com.sena.tinylog.mappers.RegistroDeDatosMapper;
import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Estudiantes;
import com.sena.tinylog.models.usuarios.RegistroDeDatos;
import com.sena.tinylog.repositoryes.AcudienteRepository;
import com.sena.tinylog.repositoryes.EstudiantesRepository;
import com.sena.tinylog.repositoryes.RegistroDeDatosRepository;
import com.sena.tinylog.services.RegistroDeDatosServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegistroDeDatosServiceImpl implements RegistroDeDatosServices {

    private final RegistroDeDatosRepository registroDatosRepository;
    private final EstudiantesRepository estudiantesRepository;
    private final AcudienteRepository acudienteRepository;
    private final RegistroDeDatosMapper registroDeDatosMapper;

    @Override
    @Transactional
    public RegistroDeDatosDtoResponse guardar(RegistroDeDatosDto dto) {
        Estudiantes estudiante = buscarEstudiante(dto.getEstudianteId());
        Acudiente acudiente = resolverAcudiente(dto.getAcudienteId(), estudiante);

        if (registroDatosRepository.findFirstByEstudianteIdOrderByIdDesc(estudiante.getId()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El estudiante ya cuenta con un registro de datos"
            );
        }

        RegistroDeDatos entidad = registroDeDatosMapper.toEntity(dto);
        entidad.setEstudiante(estudiante);
        entidad.setAcudiente(acudiente);
        if (entidad.getFechaRegistro() == null) {
            entidad.setFechaRegistro(LocalDate.now());
        }

        return registroDeDatosMapper.toDto(registroDatosRepository.save(entidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistroDeDatosDtoResponse> listarTodos() {
        return registroDatosRepository.findAll()
                .stream()
                .map(registroDeDatosMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RegistroDeDatosDtoResponse buscarPorId(Long id) {
        return registroDeDatosMapper.toDto(buscarEntidadPorId(id));
    }

    @Override
    @Transactional(readOnly = true)
    public RegistroDeDatosDtoResponse buscarPorEstudiante(Long estudianteId) {
        RegistroDeDatos registro = registroDatosRepository.findFirstByEstudianteIdOrderByIdDesc(estudianteId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró registro de datos para el estudiante con ID: " + estudianteId
                ));
        return registroDeDatosMapper.toDto(registro);
    }

    @Override
    @Transactional
    public RegistroDeDatosDtoResponse actualizar(Long id, RegistroDeDatosDto dto) {
        RegistroDeDatos existente = buscarEntidadPorId(id);
        Estudiantes estudiante = buscarEstudiante(dto.getEstudianteId());
        Acudiente acudiente = resolverAcudiente(dto.getAcudienteId(), estudiante);

        existente.setTipoSangre(dto.getTipoSangre());
        existente.setCondicionesMedicas(dto.getCondicionesMedicas());
        existente.setTelefonoEmergencia(dto.getTelefonoEmergencia());
        existente.setFechaRegistro(
                dto.getFechaRegistro() != null ? dto.getFechaRegistro() : existente.getFechaRegistro()
        );
        existente.setEstudiante(estudiante);
        existente.setAcudiente(acudiente);

        return registroDeDatosMapper.toDto(registroDatosRepository.save(existente));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        RegistroDeDatos existente = buscarEntidadPorId(id);
        registroDatosRepository.delete(existente);
    }

    private RegistroDeDatos buscarEntidadPorId(Long id) {
        return registroDatosRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Registro de datos no encontrado con ID: " + id
                ));
    }

    private Estudiantes buscarEstudiante(Long estudianteId) {
        return estudiantesRepository.findById(estudianteId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Estudiante no encontrado con ID: " + estudianteId
                ));
    }

    private Acudiente resolverAcudiente(Long acudienteId, Estudiantes estudiante) {
        if (acudienteId != null) {
            return acudienteRepository.findById(acudienteId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Acudiente no encontrado con ID: " + acudienteId
                    ));
        }
        return estudiante.getAcudiente();
    }
}