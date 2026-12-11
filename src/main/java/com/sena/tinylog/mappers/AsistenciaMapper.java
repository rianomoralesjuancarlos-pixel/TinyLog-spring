package com.sena.tinylog.mappers;

import java.util.List;

import org.mapstruct.Mapper;


import com.sena.tinylog.dtos.AsistenciaDto;

import com.sena.tinylog.models.usuarios.Asistencia;

 @Mapper(componentModel = "spring")
public interface AsistenciaMapper {

    Asistencia toEntidad(AsistenciaDto dto);


    AsistenciaDto toDto(Asistencia entidad);

    List<AsistenciaDto> toDtoList(List<Asistencia> entidades);
}