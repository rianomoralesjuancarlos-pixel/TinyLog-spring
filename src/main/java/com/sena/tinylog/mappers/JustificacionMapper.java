package com.sena.tinylog.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tinylog.dtos.JustificacionDto;
import com.sena.tinylog.models.Justificacion;
import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Docente;
import com.sena.tinylog.models.usuarios.Estudiantes;

@Mapper(componentModel = "spring")
public interface JustificacionMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "fechaAusencia", target = "fechaAusencia")
    @Mapping(source = "motivo", target = "motivo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "fechaCreacion", target = "fechaCreacion")
    @Mapping(source = "fechaRevision", target = "fechaRevision")
    @Mapping(source = "acudiente.id", target = "acudienteId")
    @Mapping(target = "nombreAcudiente", ignore = true)
    @Mapping(source = "estudiante.id", target = "estudianteId")
    @Mapping(target = "nombreEstudiante", ignore = true)
    @Mapping(target = "curso", ignore = true)
    @Mapping(source = "docente.id", target = "docenteId")
    @Mapping(target = "nombreDocente", ignore = true)
    JustificacionDto toDTO(Justificacion justificacion);

    @Mapping(source = "dto.id", target = "id")
    @Mapping(source = "dto.fechaAusencia", target = "fechaAusencia")
    @Mapping(source = "dto.motivo", target = "motivo")
    @Mapping(source = "dto.descripcion", target = "descripcion")
    @Mapping(source = "dto.estado", target = "estado")
    @Mapping(source = "dto.fechaCreacion", target = "fechaCreacion")
    @Mapping(source = "dto.fechaRevision", target = "fechaRevision")
    @Mapping(source = "acudiente", target = "acudiente")
    @Mapping(source = "estudiante", target = "estudiante")
    @Mapping(source = "docente", target = "docente")
    Justificacion toEntity(
            JustificacionDto dto,
            Acudiente acudiente,
            Estudiantes estudiante,
            Docente docente
    );
}