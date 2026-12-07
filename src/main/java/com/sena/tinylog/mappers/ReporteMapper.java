package com.sena.tinylog.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.tinylog.dtos.ReporteDto;
import com.sena.tinylog.dtos.ReporteDtoResponse;
import com.sena.tinylog.models.usuarios.Reporte;

@Mapper(componentModel = "spring")
public interface ReporteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "totalRegistros", ignore = true)
    @Mapping(target = "totalPresentes", ignore = true)
    @Mapping(target = "totalAusentes", ignore = true)
    @Mapping(target = "fechaGeneracion", ignore = true)
    Reporte toEntidad(ReporteDto reporteDto);

    @Mapping(target = "porcentajeAsistencia", expression = "java(calcularPorcentaje(reporte))")
    ReporteDtoResponse toDto(Reporte reporte);

    List<ReporteDtoResponse> toDtoList(List<Reporte> reportes);

    default Double calcularPorcentaje(Reporte reporte) {
        if (reporte == null || reporte.getTotalRegistros() == null || reporte.getTotalRegistros() == 0) {
            return 0.0;
        }
        int presentes = reporte.getTotalPresentes() != null ? reporte.getTotalPresentes() : 0;
        double porcentaje = (presentes * 100.0) / reporte.getTotalRegistros();
        return Math.round(porcentaje * 100.0) / 100.0;
    }
}