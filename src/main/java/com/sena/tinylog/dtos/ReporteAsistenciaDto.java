package com.sena.tinylog.dtos;

import java.time.LocalDate;
import java.util.List;
import com.sena.tinylog.models.usuarios.Asistencia;

public record ReporteAsistenciaDto(
        LocalDate fechaInicio,
        LocalDate fechaFin,
        long totalRegistros,
        long presentes,
        long ausentes,
        long tardanzas,
        long justificados,
        List<Asistencia> registros
) {}