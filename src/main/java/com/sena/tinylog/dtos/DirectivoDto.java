package com.sena.tinylog.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class DirectivoDto extends UsuarioDto {

    @NotBlank(message = "El cargo es obligatorio")
    @Size(max = 80, message = "El cargo no puede superar los 80 caracteres")
    private String cargo;

    @NotBlank(message = "El correo institucional es obligatorio")
    @Email(message = "El correo institucional no tiene un formato válido")
    @Size(max = 120, message = "El correo institucional no puede superar los 120 caracteres")
    private String correoInstitucional;
}