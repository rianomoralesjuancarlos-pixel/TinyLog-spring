package com.sena.tinylog.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.tinylog.dtos.JustificacionDto;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.JustificacionService;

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
@RequestMapping("/api/justificaciones")
@RequiredArgsConstructor
@Tag(name = "Justificaciones", description = "Operaciones para el envío y aprobación de justificaciones de ausencia")
public class JustificacionController {

    private final JustificacionService justificacionService;

    

    @Operation(summary = "Crear una justificación", description = "Registra una nueva justificación enviada por un acudiente en estado PENDIENTE.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Justificación creada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = JustificacionDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos o acudiente inexistente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })

    @PostMapping
    public ResponseEntity<JustificacionDto> crearJustificacion(@Valid @RequestBody JustificacionDto dto) {
        JustificacionDto creada = justificacionService.crearJustificacion(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @Operation(summary = "Listar todas las justificaciones", description = "Retorna todas las justificaciones registradas en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = JustificacionDto.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })

    @GetMapping
    public ResponseEntity<List<JustificacionDto>> listarTodas() {
        return ResponseEntity.ok(justificacionService.listarTodas());
    }

    @Operation(summary = "Listar justificaciones por acudiente", description = "Obtiene las justificaciones asociadas a un acudiente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = JustificacionDto.class)))),
            @ApiResponse(responseCode = "400", description = "ID de acudiente inválido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })

    @GetMapping("/acudiente/{acudienteId}")
    public ResponseEntity<List<JustificacionDto>> listarPorAcudiente(
            @Parameter(description = "ID del acudiente", example = "1", required = true) @PathVariable Long acudienteId) {
        return ResponseEntity.ok(justificacionService.listarPorAcudiente(acudienteId));
    }

    @GetMapping("/docente/{docenteId}")
    public ResponseEntity<List<JustificacionDto>> listarPorDocente(
            @Parameter(description = "ID del docente", example = "1", required = true) @PathVariable Long docenteId) {
        return ResponseEntity.ok(justificacionService.listarPorDocente(docenteId));
    }

    @Operation(summary = "Consultar justificación por ID", description = "Obtiene una justificación mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Justificación encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = JustificacionDto.class))),
            @ApiResponse(responseCode = "404", description = "Justificación no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })

    @GetMapping("/{id}")
    public ResponseEntity<JustificacionDto> buscarPorId(
            @Parameter(description = "ID de la justificación", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(justificacionService.obtenerPorId(id));
    }

    @Operation(summary = "Aprobar justificación", description = "Cambia el estado de una justificación de PENDIENTE a APROBADO mediante el ID de la justificación y el ID del docente en el cuerpo JSON.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Justificación aprobada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = JustificacionDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos faltantes, docente inexistente o estado inválido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Justificación o docente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/aprobar")
    public ResponseEntity<JustificacionDto> aprobarJustificacion(@RequestBody JustificacionDto dto) {
        JustificacionDto aprobada = justificacionService.aprobarJustificacion(dto);
        return ResponseEntity.ok(aprobada);
    }
}