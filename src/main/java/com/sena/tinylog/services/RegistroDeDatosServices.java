package com.sena.tinylog.services;

import java.util.List;

import com.sena.tinylog.dtos.RegistroDeDatosDto;
import com.sena.tinylog.dtos.RegistroDeDatosDtoResponse;

public interface RegistroDeDatosServices {

    RegistroDeDatosDtoResponse guardar(RegistroDeDatosDto dto);

    List<RegistroDeDatosDtoResponse> listarTodos();

    RegistroDeDatosDtoResponse buscarPorId(Long id);

    RegistroDeDatosDtoResponse buscarPorEstudiante(Long estudianteId);

    RegistroDeDatosDtoResponse actualizar(Long id, RegistroDeDatosDto dto);

    void eliminar(Long id);
}