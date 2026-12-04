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

import com.sena.tinylog.dtos.RegistroDeDatosDto;
import com.sena.tinylog.dtos.RegistroDeDatosDtoResponse;

import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.RegistroDeDatosServices;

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
@RequestMapping("/api/registro-datos")
@RequiredArgsConstructor
@Tag(name = "Registro de Datos", description = "Operaciones para la gestión de información adicional del estudiante y su acudiente")
public class RegistroDeDatosController {

    private final RegistroDeDatosServices registroDeDatosServices;

    @Operation(summary = "Registrar datos adicionales", description = "Registra la información complementaria del estudiante y su acudiente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Registro creado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegistroDeDatosDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Estudiante o acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "El estudiante ya cuenta con un registro de datos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<RegistroDeDatosDtoResponse> guardar(@Valid @RequestBody RegistroDeDatosDto dto) {
        RegistroDeDatosDtoResponse creado = registroDeDatosServices.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Listar registros de datos", description = "Retorna todos los registros de datos adicionales.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = RegistroDeDatosDtoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<RegistroDeDatosDtoResponse>> listarTodos() {
        return ResponseEntity.ok(registroDeDatosServices.listarTodos());
    }

    @Operation(summary = "Consultar registro por ID", description = "Obtiene un registro de datos mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegistroDeDatosDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RegistroDeDatosDtoResponse> buscarPorId(
            @Parameter(description = "ID del registro", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(registroDeDatosServices.buscarPorId(id));
    }

    @Operation(summary = "Consultar registro por ID de estudiante", description = "Obtiene el registro de datos asociado a un estudiante.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegistroDeDatosDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Registro o estudiante no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<RegistroDeDatosDtoResponse> buscarPorEstudiante(
            @Parameter(description = "ID del estudiante", example = "1", required = true) @PathVariable Long estudianteId) {
        return ResponseEntity.ok(registroDeDatosServices.buscarPorEstudiante(estudianteId));
    }

    @Operation(summary = "Actualizar registro de datos", description = "Actualiza un registro de datos existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegistroDeDatosDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Registro o entidad relacionada no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<RegistroDeDatosDtoResponse> actualizar(
            @Parameter(description = "ID del registro", example = "1", required = true) @PathVariable Long id,
            @Valid @RequestBody RegistroDeDatosDto dto) {
        return ResponseEntity.ok(registroDeDatosServices.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar registro de datos", description = "Elimina un registro de datos mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Registro eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del registro", example = "1", required = true) @PathVariable Long id) {
        registroDeDatosServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}