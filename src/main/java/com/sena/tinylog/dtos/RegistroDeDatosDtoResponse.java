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
public class RegistroDeDatosDtoResponse {

    private Long id;
    private String tipoSangre;
    private String condicionesMedicas;
    private String telefonoEmergencia;
    private LocalDate fechaRegistro;
    private Long estudianteId;
    private Long acudienteId;
}