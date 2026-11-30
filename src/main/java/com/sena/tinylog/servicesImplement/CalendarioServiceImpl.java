package com.sena.tinylog.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.tinylog.dtos.CalendarioDto;
import com.sena.tinylog.mappers.CalendarioMapper;
import com.sena.tinylog.models.Calendario;
import com.sena.tinylog.models.usuarios.Directivo;
import com.sena.tinylog.repositoryes.CalendarioRepository;
import com.sena.tinylog.repositoryes.DirectivoRepository;
import com.sena.tinylog.services.CalendarioServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CalendarioServiceImpl implements CalendarioServices {

    private final CalendarioRepository calendarioRepository;
    private final DirectivoRepository directivoRepository;
    private final CalendarioMapper calendarioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CalendarioDto> listar() {
        return calendarioRepository.findAll()
                .stream()
                .map(calendarioMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CalendarioDto buscarPorId(Long id) {
        Calendario calendario = calendarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Registro de calendario con id: " + id + " no encontrado"));
        return calendarioMapper.toDto(calendario);
    }

    @Override
    @Transactional
    public CalendarioDto agregar(CalendarioDto dto) {
        Calendario entidad = calendarioMapper.toEntidad(dto);
        entidad.setDirectivo(obtenerDirectivo());

        Calendario guardado = calendarioRepository.save(entidad);
        return calendarioMapper.toDto(guardado);
    }

    @Override
    @Transactional
    public CalendarioDto editar(Long id, CalendarioDto dto) {
        Calendario existente = calendarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Registro de calendario con id: " + id + " no encontrado"));

        existente.setTitulo(dto.getTitulo());
        existente.setDescripcion(dto.getDescripcion());
        existente.setFechaInicio(dto.getFechaInicio());
        existente.setFechaFin(dto.getFechaFin());
        existente.setTipo(dto.getTipo());
        existente.setDirectivo(obtenerDirectivo());

        Calendario actualizado = calendarioRepository.save(existente);
        return calendarioMapper.toDto(actualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Calendario calendario = calendarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Registro de calendario con id: " + id + " no encontrado"));
        calendarioRepository.delete(calendario);
    }

    private Directivo obtenerDirectivo() {
        return directivoRepository.findAll()
                .stream()
                .findFirst()
                .orElse(null);
    }
}