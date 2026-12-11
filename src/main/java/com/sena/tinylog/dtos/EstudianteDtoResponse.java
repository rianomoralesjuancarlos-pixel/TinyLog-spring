package com.sena.tinylog.dtos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteDtoResponse {

    private Long id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private String nivel;
    private String salon;
    private String observaciones;
    private Long acudienteId;
    private Long docenteId;
    private String nombreDocente;
}