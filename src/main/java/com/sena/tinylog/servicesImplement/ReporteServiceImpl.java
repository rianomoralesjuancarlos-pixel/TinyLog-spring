package com.sena.tinylog.servicesImplement;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.sena.tinylog.dtos.ReporteDto;
import com.sena.tinylog.dtos.ReporteDtoResponse;
import com.sena.tinylog.mappers.ReporteMapper;
import com.sena.tinylog.models.usuarios.Asistencia;
import com.sena.tinylog.models.usuarios.Reporte;
import com.sena.tinylog.repositoryes.AsistenciaRepository;
import com.sena.tinylog.repositoryes.ReporteRepository;
import com.sena.tinylog.services.ReporteServices;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ReporteServiceImpl implements ReporteServices {

    private final ReporteRepository reporteRepository;
    private final AsistenciaRepository asistenciaRepository;
    private final ReporteMapper reporteMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ReporteDtoResponse> listar(String tipoReporte, Long estudianteId) {
        if (tipoReporte != null && !tipoReporte.isBlank()) {
            return reporteMapper.toDtoList(reporteRepository.findByTipoReporte(tipoReporte));
        }
        if (estudianteId != null) {
            return reporteMapper.toDtoList(reporteRepository.findByEstudianteId(estudianteId));
        }
        return reporteMapper.toDtoList(reporteRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public ReporteDtoResponse buscarPorId(Long id) {
        return reporteMapper.toDto(obtenerEntidad(id));
    }

    @Override
    public ReporteDtoResponse generar(ReporteDto dto) {
        validarRangoFechas(dto.getFechaInicio(), dto.getFechaFin());

        List<Asistencia> asistenciasFiltradas = consultarAsistenciasEnRango(
                dto.getFechaInicio(),
                dto.getFechaFin(),
                dto.getEstudianteId(),
                dto.getDocenteId()
        );

        int totalRegistros = asistenciasFiltradas.size();
        int totalPresentes = (int) asistenciasFiltradas.stream()
                .filter(a -> "PRESENTE".equalsIgnoreCase(a.getEstadoEstudiante()))
                .count();
        int totalAusentes = (int) asistenciasFiltradas.stream()
                .filter(a -> "AUSENTE".equalsIgnoreCase(a.getEstadoEstudiante()))
                .count();

        Reporte reporte = reporteMapper.toEntidad(dto);
        reporte.setTotalRegistros(totalRegistros);
        reporte.setTotalPresentes(totalPresentes);
        reporte.setTotalAusentes(totalAusentes);

        return reporteMapper.toDto(reporteRepository.save(reporte));
    }

    @Override
    public ReporteDtoResponse editar(Long id, ReporteDto dto) {
        validarRangoFechas(dto.getFechaInicio(), dto.getFechaFin());
        Reporte reporte = obtenerEntidad(id);

        List<Asistencia> asistenciasFiltradas = consultarAsistenciasEnRango(
                dto.getFechaInicio(),
                dto.getFechaFin(),
                dto.getEstudianteId(),
                dto.getDocenteId()
        );

        int totalRegistros = asistenciasFiltradas.size();
        int totalPresentes = (int) asistenciasFiltradas.stream()
                .filter(a -> "PRESENTE".equalsIgnoreCase(a.getEstadoEstudiante()))
                .count();
        int totalAusentes = (int) asistenciasFiltradas.stream()
                .filter(a -> "AUSENTE".equalsIgnoreCase(a.getEstadoEstudiante()))
                .count();

        reporte.setTitulo(dto.getTitulo());
        reporte.setTipoReporte(dto.getTipoReporte());
        reporte.setFechaInicio(dto.getFechaInicio());
        reporte.setFechaFin(dto.getFechaFin());
        reporte.setEstudianteId(dto.getEstudianteId());
        reporte.setDocenteId(dto.getDocenteId());
        reporte.setObservaciones(dto.getObservaciones());
        reporte.setTotalRegistros(totalRegistros);
        reporte.setTotalPresentes(totalPresentes);
        reporte.setTotalAusentes(totalAusentes);

        return reporteMapper.toDto(reporteRepository.save(reporte));
    }

    @Override
    public void eliminar(Long id) {
        Reporte reporte = obtenerEntidad(id);
        reporteRepository.delete(reporte);
    }

    private List<Asistencia> consultarAsistenciasEnRango(
            LocalDate inicio,
            LocalDate fin,
            Long estudianteId,
            Long docenteId
    ) {
        return asistenciaRepository.findAll().stream()
                .filter(a -> a.getFecha() != null
                        && !a.getFecha().isBefore(inicio)
                        && !a.getFecha().isAfter(fin))
                .filter(a -> estudianteId == null || estudianteId.equals(a.getEstudianteId()))
                .filter(a -> docenteId == null || docenteId.equals(a.getDocenteId()))
                .toList();
    }

    private void validarRangoFechas(LocalDate inicio, LocalDate fin) {
        if (inicio != null && fin != null && fin.isBefore(inicio)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }
    }

    private Reporte obtenerEntidad(Long id) {
        return reporteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reporte no encontrado con ID: " + id));
    }
}