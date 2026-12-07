package com.sena.tinylog.services;

import java.util.List;

import com.sena.tinylog.dtos.ReporteDto;
import com.sena.tinylog.dtos.ReporteDtoResponse;

public interface ReporteServices {

    List<ReporteDtoResponse> listar(String tipoReporte, Long estudianteId);

    ReporteDtoResponse buscarPorId(Long id);

    ReporteDtoResponse generar(ReporteDto dto);

    ReporteDtoResponse editar(Long id, ReporteDto dto);

    void eliminar(Long id);
}