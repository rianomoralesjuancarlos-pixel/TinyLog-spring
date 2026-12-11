package com.sena.tinylog.services;

import java.util.List;

import com.sena.tinylog.dtos.EstudianteDtoResponse;
import com.sena.tinylog.dtos.EstudiantesDto;

public interface EstudiantesServices {

    EstudianteDtoResponse guardar(EstudiantesDto dto);

    List<EstudianteDtoResponse> listarTodos();

    EstudianteDtoResponse buscarPorId(Long id);

    List<EstudianteDtoResponse> listarPorAcudiente(Long acudienteId);

    List<EstudianteDtoResponse> listarPorDocente(Long docenteId);

    EstudianteDtoResponse actualizar(Long id, EstudiantesDto dto);

    void eliminar(Long id);
}


