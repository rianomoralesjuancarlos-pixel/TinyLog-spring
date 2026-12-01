package com.sena.tinylog.dtos;

import java.time.LocalDate;


import com.sena.tinylog.models.usuarios.EstadoAsistencia;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistroAsistenciaRequest(
        @NotNull Long estudianteId,
        @NotBlank String estudianteNombre,
        @NotNull Long docenteId,
        @NotNull LocalDate fecha,

        @NotBlank String estadoEstudiante,

        @NotNull EstadoAsistencia estado,
        String observacion
) {}