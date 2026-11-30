package com.sena.tinylog.services;

import java.time.LocalDate;
import java.util.List;

import com.sena.tinylog.dtos.RegistroAsistenciaRequest;
import com.sena.tinylog.dtos.ReporteAsistenciaDto;
import com.sena.tinylog.models.usuarios.Asistencia;

public interface AsistenciaService {

    Asistencia guardarOActualizar(RegistroAsistenciaRequest request);

    List<Asistencia> listarPorFecha(LocalDate fecha);

    ReporteAsistenciaDto generarReporte(LocalDate fechaInicio, LocalDate fechaFin);
}