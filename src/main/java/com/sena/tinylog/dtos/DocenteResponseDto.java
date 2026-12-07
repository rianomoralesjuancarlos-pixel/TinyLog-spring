package com.sena.tinylog.dtos;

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
public class DocenteResponseDto extends UsuarioDtoResponse {

    private String cargo;
    private Double salario;
    private String correoInstitucional;
}