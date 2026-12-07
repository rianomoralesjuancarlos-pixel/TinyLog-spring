package com.sena.tinylog.services;

import java.time.LocalDate;
import java.util.List;

import com.sena.tinylog.dtos.AsistenciaDto;

public interface AsistenciaServices {

    List<AsistenciaDto> listar(LocalDate fecha, Long estudianteId);

    AsistenciaDto buscarPorId(Long id);

    AsistenciaDto agregar(AsistenciaDto dto);

    List<AsistenciaDto> agregarLote(List<AsistenciaDto> dtos);

    AsistenciaDto editar(Long id, AsistenciaDto dto);

    AsistenciaDto actualizarEstado(Long id, String estadoEstudiante);

    void eliminar(Long id);
}