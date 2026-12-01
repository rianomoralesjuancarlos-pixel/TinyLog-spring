package com.sena.tinylog.mappers;

import org.springframework.stereotype.Component;

import com.sena.tinylog.dtos.JustificacionDto;
import com.sena.tinylog.models.Justificacion;
import com.sena.tinylog.models.usuarios.Acudiente;

@Component
public class JustificacionMapper {

    public Justificacion toEntity(JustificacionDto dto, Acudiente acudiente) {
        if (dto == null) {
            return null;
        }

        return Justificacion.builder()
                .fechaAusencia(dto.getFechaAusencia())
                .motivo(dto.getMotivo())
                .descripcion(dto.getDescripcion())
                .acudiente(acudiente)
                .build();
    }

    public JustificacionDto toDTO(Justificacion entity) {
        if (entity == null) {
            return null;
        }

        Long acudienteId = null;
        String nombreAcudiente = null;

        if (entity.getAcudiente() != null) {
            acudienteId = entity.getAcudiente().getId();
            String nombres = entity.getAcudiente().getNom() != null ? entity.getAcudiente().getNom() : "";
            String apellidos = entity.getAcudiente().getApe() != null ? entity.getAcudiente().getApe() : "";
            nombreAcudiente = (nombres + " " + apellidos).trim();
        }

        return JustificacionDto.builder()
                .id(entity.getId())
                .fechaAusencia(entity.getFechaAusencia())
                .motivo(entity.getMotivo())
                .descripcion(entity.getDescripcion())
                .estado(entity.getEstado())
                .fechaCreacion(entity.getFechaCreacion())
                .acudienteId(acudienteId)
                .nombreAcudiente(nombreAcudiente)
                .build();
    }
}