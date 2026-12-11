package com.sena.tinylog.dtos;

import jakarta.validation.constraints.NotNull;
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
public class AcudienteDto extends UsuarioDto {

    @NotNull(message = "El tipo de acudiente es obligatorio")
    private Byte tipAcu;

}