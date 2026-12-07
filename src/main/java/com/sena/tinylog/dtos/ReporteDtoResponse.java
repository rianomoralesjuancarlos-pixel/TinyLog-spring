package com.sena.tinylog.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ReporteDtoResponse extends UsuarioDtoResponse {

    private Long id;
    private String titulo;
    private String tipoReporte;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Long estudianteId;
    private Long docenteId;
    private String observaciones;
    private Integer totalRegistros;
    private Integer totalPresentes;
    private Integer totalAusentes;
    private Double porcentajeAsistencia;
    private LocalDateTime fechaGeneracion;
}