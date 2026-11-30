package com.sena.tinylog.services;

import java.util.List;
import com.sena.tinylog.dtos.CalendarioDto;

public interface CalendarioServices {

    List<CalendarioDto> listar();

    CalendarioDto buscarPorId(Long id);

    CalendarioDto agregar(CalendarioDto dto);

    CalendarioDto editar(Long id, CalendarioDto dto);

    void eliminar(Long id);
}