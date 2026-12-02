package com.sena.tinylog.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter 
@Setter @AllArgsConstructor 
@NoArgsConstructor 
@SuperBuilder 
public class EstudiantesDto {

    private Long id; // Útil si reutilizas el DTO en actualización o consultas

    @Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El nivel es obligatorio")
    @Size(max = 30, message = "El nivel no puede superar los 30 caracteres")
    private String nivel;

    @NotBlank(message = "El salón es obligatorio")
    @Size(max = 30, message = "El salón no puede superar los 30 caracteres")
    private String salon;

    @Size(max = 255, message = "Las observaciones no pueden superar los 255 caracteres")
    private String observaciones;

    @NotNull(message = "El ID del acudiente es obligatorio")
    private Long acudienteId;

    

}
