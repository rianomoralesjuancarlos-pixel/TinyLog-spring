package com.sena.tinylog.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tinylog.dtos.AsistenciaDto;
import com.sena.tinylog.models.usuarios.Asistencia;

@Mapper(componentModel = "spring")
public interface AsistenciaMapper {

    @Mapping(target = "id", ignore = true)
    Asistencia toEntidad(AsistenciaDto asistenciaDto);

    AsistenciaDto toDto(Asistencia asistencia);

    List<AsistenciaDto> toDtoList(List<Asistencia> asistencias);
}