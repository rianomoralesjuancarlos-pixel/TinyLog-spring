package com.sena.tinylog.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.sena.tinylog.dtos.ReporteDto;
import com.sena.tinylog.dtos.ReporteDtoResponse;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.ReporteServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
@Tag(name = "Reportes", description = "Generación y consulta de reportes de asistencia del jardín")
public class ReporteController {

    private final ReporteServices reporteService;

    @Operation(summary = "Listar reportes", description = "Retorna los reportes generados o filtrados por tipo o estudiante.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ReporteDtoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<ReporteDtoResponse>> listar(
            @Parameter(description = "Tipo de reporte", example = "ASISTENCIA_DIARIA")
            @RequestParam(required = false) String tipoReporte,
            @Parameter(description = "ID del estudiante", example = "1")
            @RequestParam(required = false) Long estudianteId) {
        return ResponseEntity.ok(reporteService.listar(tipoReporte, estudianteId));
    }

    @Operation(summary = "Consultar reporte por ID", description = "Obtiene un reporte por su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reporte encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReporteDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Reporte no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ReporteDtoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reporteService.buscarPorId(id));
    }

    @Operation(summary = "Generar reporte de asistencia", description = "Calcula estadísticas de asistencia en un rango de fechas y guarda el reporte.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reporte generado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReporteDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos o rango de fechas inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<ReporteDtoResponse> generar(@Valid @RequestBody ReporteDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reporteService.generar(dto));
    }

    @Operation(summary = "Editar y recalcular reporte", description = "Actualiza los criterios del reporte y recalcula sus totales de asistencia.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reporte actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReporteDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Reporte no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ReporteDtoResponse> editar(@PathVariable Long id, @Valid @RequestBody ReporteDto dto) {
        return ResponseEntity.ok(reporteService.editar(id, dto));
    }

    @Operation(summary = "Eliminar reporte", description = "Elimina un reporte mediante su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Reporte eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Reporte no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        reporteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}