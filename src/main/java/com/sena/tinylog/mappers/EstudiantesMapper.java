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
    @Mapping(source = "docente.id", target = "docenteId")
    @Mapping(target = "nombreDocente", expression = "java(nombreCompletoDocente(estudiantes))")
    EstudianteDtoResponse toDto(Estudiantes estudiantes);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "acudiente", ignore = true)
    @Mapping(target = "docente", ignore = true)
    Estudiantes toEntity(EstudiantesDto dto);

    default String nombreCompletoDocente(Estudiantes estudiantes) {
        if (estudiantes == null || estudiantes.getDocente() == null) return "";
        String nombre = estudiantes.getDocente().getNom() != null
                ? estudiantes.getDocente().getNom() : "";
        String apellido = estudiantes.getDocente().getApe() != null
                ? estudiantes.getDocente().getApe() : "";
        return (nombre + " " + apellido).trim();
    }

    default Acudiente mapLongToAcudiente(Long acudienteId) {
        if (acudienteId == null) {
            return null;
        }
        Acudiente acudiente = new Acudiente();
        acudiente.setId(acudienteId);
        return acudiente;
    }
}
