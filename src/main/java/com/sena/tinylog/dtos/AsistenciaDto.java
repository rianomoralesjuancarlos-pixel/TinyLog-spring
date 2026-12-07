package com.sena.tinylog.dtos;

import java.time.LocalDate;

import com.sena.tinylog.models.usuarios.EstadoAsistencia;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AsistenciaDto {

    private Long id;

    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long estudianteId;

    @NotBlank(message = "El nombre del estudiante es obligatorio")
    @Size(max = 120, message = "El nombre del estudiante no puede superar los 120 caracteres")
    private String estudianteNombre;

    @NotNull(message = "El ID del docente es obligatorio")
    private Long docenteId;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "El estado del estudiante es obligatorio")
    @Size(max = 20, message = "El estado no puede superar los 20 caracteres")
    private String estadoEstudiante;

    private EstadoAsistencia estado;

    @Size(max = 255, message = "La observación no puede superar los 255 caracteres")
    private String observacion;
}