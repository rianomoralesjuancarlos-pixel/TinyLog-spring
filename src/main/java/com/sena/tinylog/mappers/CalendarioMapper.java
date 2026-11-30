package com.sena.tinylog.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tinylog.dtos.CalendarioDto;
import com.sena.tinylog.models.Calendario;

@Mapper(componentModel = "spring")
public interface CalendarioMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "directivo", ignore = true)
    Calendario toEntidad(CalendarioDto calendarioDto);

    @Mapping(source = "directivo.nom", target = "nombreDirectivo")
    CalendarioDto toDto(Calendario calendario);
}
