package com.sena.tinylog.services;

import java.time.LocalDate;
import java.util.List;

import com.sena.tinylog.dtos.AsistenciaDto;
import com.sena.tinylog.models.usuarios.Asistencia;

public interface AsistenciaServices {

    Asistencia guardarOActualizar(AsistenciaDto request);

    List<AsistenciaDto> listar(LocalDate fecha, Long estudianteId);

    AsistenciaDto buscarPorId(Long id);

    AsistenciaDto agregar(AsistenciaDto dto);

    List<AsistenciaDto> agregarLote(List<AsistenciaDto> dtos);

    AsistenciaDto editar(Long id, AsistenciaDto dto);

    AsistenciaDto actualizarEstado(Long id, String estadoEstudiante);

    void eliminar(Long id);

    List<AsistenciaDto> generarReporte(LocalDate fechaInicio, LocalDate fechaFin);
}