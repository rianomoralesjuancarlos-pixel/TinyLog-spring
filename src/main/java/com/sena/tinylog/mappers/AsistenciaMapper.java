package com.sena.tinylog.mappers;

import com.sena.tinylog.dtos.RegistroAsistenciaRequest;
import com.sena.tinylog.models.usuarios.Asistencia;

public interface AsistenciaMapper {

    default Asistencia toEntity(RegistroAsistenciaRequest request) {
        Asistencia asistencia = new Asistencia();
        actualizarEntidad(request, asistencia);
        return asistencia;
    }

    default void actualizarEntidad(RegistroAsistenciaRequest request, Asistencia asistencia) {
        asistencia.setEstudianteId(request.estudianteId());
        asistencia.setEstudianteNombre(request.estudianteNombre());
        asistencia.setDocenteId(request.docenteId());
        asistencia.setFecha(request.fecha());
        asistencia.setEstadoEstudiante(request.estadoEstudiante().trim().toUpperCase());
        asistencia.setObservacion(request.observacion());
    }
}