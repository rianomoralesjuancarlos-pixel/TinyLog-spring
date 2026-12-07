package com.sena.tinylog.dtos;

import java.time.LocalDate;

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
public class RegistroDeDatosDtoResponse {

private Long id;
    private String tipoSangre;
    private String condicionesMedicas;
    private String telefonoEmergencia;
    private LocalDate fechaRegistro;

    // Datos del niño (Estudiante)
    private Long estudianteId;
    private String nombreEstudiante;
    private String apellidoEstudiante;
    private LocalDate fechaNacimientoEstudiante;
    private String nivel;
    private String salon;

    // Datos del padre / acudiente
    private Long acudienteId;
    private String nombreAcudiente;
    private String apellidoAcudiente;
    private String telefonoAcudiente;
    private String tipoAcudiente;
}