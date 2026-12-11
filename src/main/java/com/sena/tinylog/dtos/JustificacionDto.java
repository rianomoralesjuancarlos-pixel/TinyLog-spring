package com.sena.tinylog.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionDto {

    private Long id;

    @NotNull(message = "La fecha de ausencia es obligatoria")
    private LocalDate fechaAusencia;

    @NotBlank(message = "El motivo es obligatorio")
    @Size(max = 100, message = "El motivo no puede superar los 100 caracteres")
    private String motivo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 255, message = "La descripción no puede superar los 255 caracteres")
    private String descripcion;

    @Size(max = 30, message = "El estado no puede superar los 30 caracteres")
    private String estado;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaRevision;

    @NotNull(message = "El ID del acudiente es obligatorio")
    private Long acudienteId;

    @Size(max = 160, message = "El nombre del acudiente no puede superar los 160 caracteres")
    private String nombreAcudiente;

    private Long estudianteId;

    @Size(max = 160, message = "El nombre del estudiante no puede superar los 160 caracteres")
    private String nombreEstudiante;

    @Size(max = 60, message = "El curso no puede superar los 60 caracteres")
    private String curso;

    private Long docenteId;

    @Size(max = 160, message = "El nombre del docente no puede superar los 160 caracteres")
    private String nombreDocente;
}