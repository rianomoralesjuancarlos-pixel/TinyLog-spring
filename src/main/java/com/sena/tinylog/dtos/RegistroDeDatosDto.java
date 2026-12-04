package com.sena.tinylog.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroDeDatosDto {

    @Size(max = 10, message = "El tipo de sangre no puede superar los 10 caracteres")
    private String tipoSangre;


    @Size(max = 255, message = "Las condiciones médicas no pueden superar los 255 caracteres")
    private String condicionesMedicas;

    @Size(max = 20, message = "El teléfono de emergencia no puede superar los 20 caracteres")
    private String telefonoEmergencia;

    @PastOrPresent(message = "La fecha de registro no puede ser futura")
    private LocalDate fechaRegistro;

    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long estudianteId;

    private Long acudienteId;
}