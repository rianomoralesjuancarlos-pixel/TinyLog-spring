package com.sena.tinylog.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tinylog.dtos.EstudianteDtoResponse;
import com.sena.tinylog.dtos.EstudiantesDto;
import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Estudiantes;

@Mapper(componentModel = "spring")
public interface EstudiantesMapper {

    @Mapping(source = "acudiente.id", target = "acudienteId")
    EstudianteDtoResponse toDto(Estudiantes estudiantes);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "acudiente", ignore = true)
    Estudiantes toEntity(EstudiantesDto dto);

    default Acudiente mapLongToAcudiente(Long acudienteId) {
        if (acudienteId == null) {
            return null;
        }
        Acudiente acudiente = new Acudiente();
        acudiente.setId(acudienteId);
        return acudiente;
    }
}
