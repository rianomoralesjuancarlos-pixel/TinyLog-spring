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

import com.sena.tinylog.dtos.DirectivoDto;
import com.sena.tinylog.dtos.DirectivoDtoResponse;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.DirectivoServices;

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
@RequestMapping("/api/directivos")
@RequiredArgsConstructor
@Tag(name = "Directivos", description = "Operaciones para la gestión del directivo (rector) en el sistema")
public class DirectivoController {

    private final DirectivoServices directivoServices;

    @Operation(summary = "Registrar un nuevo directivo", description = "Registra un nuevo directivo en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Directivo registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DirectivoDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<DirectivoDtoResponse> guardar(@Valid @RequestBody DirectivoDto dto) {
        DirectivoDtoResponse creado = directivoServices.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Listar todos los directivos", description = "Retorna todos los directivos registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = DirectivoDtoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<DirectivoDtoResponse>> listarTodos() {
        return ResponseEntity.ok(directivoServices.listarTodos());
    }

    @Operation(summary = "Consultar directivo por ID", description = "Obtiene un directivo mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Directivo encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DirectivoDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Directivo no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DirectivoDtoResponse> buscarPorId(
            @Parameter(description = "ID del directivo", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(directivoServices.buscarPorId(id));
    }

    @Operation(summary = "Actualizar directivo", description = "Actualiza los datos de un directivo existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Directivo actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DirectivoDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Directivo no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<DirectivoDtoResponse> actualizar(
            @Parameter(description = "ID del directivo", example = "1", required = true) @PathVariable Long id,
            @Valid @RequestBody DirectivoDto dto) {
        return ResponseEntity.ok(directivoServices.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar directivo", description = "Elimina un directivo mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Directivo eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Directivo no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del directivo", example = "1", required = true) @PathVariable Long id) {
        directivoServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}