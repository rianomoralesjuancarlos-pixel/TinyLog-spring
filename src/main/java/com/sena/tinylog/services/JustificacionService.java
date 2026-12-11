package com.sena.tinylog.services;

import java.util.List;

import com.sena.tinylog.dtos.JustificacionDto;

public interface JustificacionService {

    JustificacionDto crearJustificacion(JustificacionDto dto);

    List<JustificacionDto> listarPorAcudiente(Long acudienteId);

    List<JustificacionDto> listarPorDocente(Long docenteId);

    List<JustificacionDto> listarTodas();

    JustificacionDto obtenerPorId(Long id);

    JustificacionDto aprobarJustificacion(JustificacionDto dto);
}