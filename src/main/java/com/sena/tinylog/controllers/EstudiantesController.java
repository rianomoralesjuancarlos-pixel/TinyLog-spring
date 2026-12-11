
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
import org.springframework.web.bind.annotation.RestController;

import com.sena.tinylog.dtos.EstudianteDtoResponse;
import com.sena.tinylog.dtos.EstudiantesDto;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.EstudiantesServices;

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
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor
@Tag(name = "Estudiantes", description = "Operaciones para la gestión de niños/estudiantes del jardín")
public class EstudiantesController {

    private final EstudiantesServices estudiantesService;

    @Operation(summary = "Registrar un nuevo estudiante", description = "Registra un niño de jardín vinculado a un acudiente existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Estudiante registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstudianteDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<EstudianteDtoResponse> guardar(@Valid @RequestBody EstudiantesDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudiantesService.guardar(dto));
    }

    @Operation(summary = "Listar todos los estudiantes", description = "Retorna todos los estudiantes registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = EstudianteDtoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<EstudianteDtoResponse>> listarTodos() {
        return ResponseEntity.ok(estudiantesService.listarTodos());
    }

    @Operation(summary = "Consultar estudiante por ID", description = "Obtiene un estudiante mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estudiante encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstudianteDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDtoResponse> buscarPorId(
            @Parameter(description = "ID del estudiante", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(estudiantesService.buscarPorId(id));
    }

    @Operation(summary = "Listar estudiantes por acudiente", description = "Retorna todos los estudiantes asociados a un acudiente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = EstudianteDtoResponse.class)))),
            @ApiResponse(responseCode = "404", description = "Acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/acudiente/{acudienteId}")
    public ResponseEntity<List<EstudianteDtoResponse>> listarPorAcudiente(
            @Parameter(description = "ID del acudiente", example = "1", required = true) @PathVariable Long acudienteId) {
        return ResponseEntity.ok(estudiantesService.listarPorAcudiente(acudienteId));
    }

    @GetMapping("/docente/{docenteId}")
    public ResponseEntity<List<EstudianteDtoResponse>> listarPorDocente(
            @Parameter(description = "ID del docente", example = "1", required = true) @PathVariable Long docenteId) {
        return ResponseEntity.ok(estudiantesService.listarPorDocente(docenteId));
    }

    @Operation(summary = "Actualizar estudiante", description = "Actualiza los datos de un estudiante existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estudiante actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstudianteDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Estudiante o acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<EstudianteDtoResponse> actualizar(
            @Parameter(description = "ID del estudiante", example = "1", required = true) @PathVariable Long id,
            @Valid @RequestBody EstudiantesDto dto) {
        return ResponseEntity.ok(estudiantesService.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar estudiante", description = "Elimina un estudiante mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Estudiante eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del estudiante", example = "1", required = true) @PathVariable Long id) {
        estudiantesService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}


