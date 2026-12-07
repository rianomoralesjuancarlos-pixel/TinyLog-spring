package com.sena.tinylog.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sena.tinylog.dtos.AsistenciaDto;
import com.sena.tinylog.dtos.RegistroAsistenciaRequest;
import com.sena.tinylog.dtos.ReporteAsistenciaDto;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.models.usuarios.Asistencia;
import com.sena.tinylog.services.AsistenciaServices;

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
@RequestMapping("/api/asistencias")
@RequiredArgsConstructor
@Tag(name = "Asistencia", description = "Gestión diaria y reportes de asistencia de estudiantes")
public class AsistenciaController {

    private final AsistenciaServices asistenciaService;

    @Operation(summary = "Registrar o actualizar asistencia", description = "Crea o actualiza el registro único de asistencia por estudiante y fecha.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Asistencia guardada o actualizada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Asistencia.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/registrar")
    public ResponseEntity<Asistencia> guardarOActualizar(@Valid @RequestBody RegistroAsistenciaRequest request) {
        return ResponseEntity.ok(asistenciaService.guardarOActualizar(request));
    }

    @Operation(summary = "Generar reporte de asistencia", description = "Genera el consolidado de asistencias entre dos fechas.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reporte generado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReporteAsistenciaDto.class))),
            @ApiResponse(responseCode = "400", description = "Rango de fechas inválido"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/reporte")
    public ResponseEntity<ReporteAsistenciaDto> generarReporte(
            @Parameter(description = "Fecha inicial (YYYY-MM-DD)", example = "2026-12-01", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @Parameter(description = "Fecha final (YYYY-MM-DD)", example = "2026-12-07", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return ResponseEntity.ok(asistenciaService.generarReporte(fechaInicio, fechaFin));
    }

    @Operation(summary = "Listar asistencias", description = "Retorna todas las asistencias o las filtradas por fecha o estudiante.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AsistenciaDto.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<AsistenciaDto>> listar(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) Long estudianteId) {
        return ResponseEntity.ok(asistenciaService.listar(fecha, estudianteId));
    }

    @Operation(summary = "Consultar asistencia por ID", description = "Obtiene un registro de asistencia por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Asistencia encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AsistenciaDto.class))),
            @ApiResponse(responseCode = "404", description = "Asistencia no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AsistenciaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(asistenciaService.buscarPorId(id));
    }

    @Operation(summary = "Registrar asistencia", description = "Registra la asistencia de un estudiante en una fecha.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Asistencia registrada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AsistenciaDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<AsistenciaDto> agregar(@Valid @RequestBody AsistenciaDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asistenciaService.agregar(dto));
    }

    @Operation(summary = "Registrar asistencia en lote", description = "Registra múltiples asistencias para una jornada.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Asistencias registradas correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AsistenciaDto.class)))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/lote")
    public ResponseEntity<List<AsistenciaDto>> agregarLote(@Valid @RequestBody List<AsistenciaDto> dtos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asistenciaService.agregarLote(dtos));
    }

    @Operation(summary = "Editar asistencia", description = "Actualiza un registro de asistencia existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Asistencia actualizada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AsistenciaDto.class))),
            @ApiResponse(responseCode = "404", description = "Asistencia no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AsistenciaDto> editar(@PathVariable Long id, @Valid @RequestBody AsistenciaDto dto) {
        return ResponseEntity.ok(asistenciaService.editar(id, dto));
    }

    @Operation(summary = "Actualizar estado del estudiante", description = "Actualiza únicamente estadoEstudiante.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AsistenciaDto.class))),
            @ApiResponse(responseCode = "404", description = "Asistencia no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PatchMapping("/{id}/estado")
    public ResponseEntity<AsistenciaDto> actualizarEstado(@PathVariable Long id, @RequestParam String estadoEstudiante) {
        return ResponseEntity.ok(asistenciaService.actualizarEstado(id, estadoEstudiante));
    }

    @Operation(summary = "Eliminar asistencia", description = "Elimina un registro de asistencia por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Asistencia eliminada correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Asistencia no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        asistenciaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}