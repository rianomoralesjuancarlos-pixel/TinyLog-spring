package com.sena.tinylog.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.sena.tinylog.dtos.JustificacionDto;
import com.sena.tinylog.models.Justificacion;
import com.sena.tinylog.models.usuarios.Acudiente;

@Mapper(componentModel = "spring")
public interface JustificacionMapper {

    @Mapping(source = "acudiente.id", target = "acudienteId")
    @Mapping(source = "id", target = "id")
    @Mapping(source = "fechaAusencia", target = "fechaAusencia")
    @Mapping(source = "motivo", target = "motivo")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "fechaCreacion", target = "fechaCreacion")
    @Mapping(target = "nombreAcudiente", ignore = true)
    JustificacionDto toDTO(Justificacion justificacion);

    @Mapping(source = "dto.id", target = "id")
    @Mapping(source = "dto.fechaAusencia", target = "fechaAusencia")
    @Mapping(source = "dto.motivo", target = "motivo")
    @Mapping(source = "dto.descripcion", target = "descripcion")
    @Mapping(source = "dto.estado", target = "estado")
    @Mapping(source = "dto.fechaCreacion", target = "fechaCreacion")
    @Mapping(source = "acudiente", target = "acudiente")
    Justificacion toEntity(JustificacionDto dto, Acudiente acudiente);

}