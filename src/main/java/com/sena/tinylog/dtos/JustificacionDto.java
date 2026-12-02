package com.sena.tinylog.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
    private LocalDate fechaAusencia;
    private String motivo;
    private String descripcion;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaRevision;
    private Long acudienteId;
    private String nombreAcudiente;
    private Long docenteId;
    private String nombreDocente;
}