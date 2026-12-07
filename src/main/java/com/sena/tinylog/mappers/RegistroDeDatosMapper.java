package com.sena.tinylog.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tinylog.dtos.RegistroDeDatosDto;
import com.sena.tinylog.dtos.RegistroDeDatosDtoResponse;
import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Estudiantes;
import com.sena.tinylog.models.usuarios.RegistroDeDatos;
import com.sena.tinylog.models.usuarios.TiposAcudiente;

@Mapper(componentModel = "spring")
public interface RegistroDeDatosMapper {

    @Mapping(source = "estudiante.id", target = "estudianteId")
    @Mapping(source = "estudiante.nombre", target = "nombreEstudiante")
    @Mapping(source = "estudiante.apellido", target = "apellidoEstudiante")
    @Mapping(source = "estudiante.fechaNacimiento", target = "fechaNacimientoEstudiante")
    @Mapping(source = "estudiante.nivel", target = "nivel")
    @Mapping(source = "estudiante.salon", target = "salon")
    @Mapping(source = "acudiente.id", target = "acudienteId")
    @Mapping(source = "acudiente.nom", target = "nombreAcudiente")
    @Mapping(source = "acudiente.ape", target = "apellidoAcudiente")
    @Mapping(source = "acudiente.tel", target = "telefonoAcudiente")
    @Mapping(source = "acudiente.tipoAcudiente", target = "tipoAcudiente")
    RegistroDeDatosDtoResponse toDto(RegistroDeDatos registroDeDatos);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "estudianteId", target = "estudiante")
    @Mapping(source = "acudienteId", target = "acudiente")
    RegistroDeDatos toEntity(RegistroDeDatosDto dto);

    default Estudiantes mapEstudiante(Long estudianteId) {
        if (estudianteId == null) {
            return null;
        }
        Estudiantes estudiante = new Estudiantes();
        estudiante.setId(estudianteId);
        return estudiante;
    }

    default Acudiente mapAcudiente(Long acudienteId) {
        if (acudienteId == null) {
            return null;
        }
        Acudiente acudiente = new Acudiente();
        acudiente.setId(acudienteId);
        return acudiente;
    }
    default String mapTipoAcudiente(TiposAcudiente tipoAcudiente) {
    if (tipoAcudiente == null) {
        return null;
    }
    // Reemplaza getNombre() por el getter real de TiposAcudiente
    return tipoAcudiente.getNom_TipoAcu();
}
    
}