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

import com.sena.tinylog.dtos.DocenteDto;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.DocenteServices;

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
@RequestMapping("/api/docentes")
@RequiredArgsConstructor
@Tag(name = "Docentes", description = "Operaciones para la gestión de docentes del jardín")
public class DocenteController {

    private final DocenteServices docenteServices;

    @Operation(summary = "Registrar un nuevo docente", description = "Registra un nuevo docente en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Docente registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DocenteDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<DocenteDto> guardar(@Valid @RequestBody DocenteDto dto) {
        DocenteDto creado = docenteServices.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Listar todos los docentes", description = "Retorna todos los docentes registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = DocenteDto.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<DocenteDto>> listarDoc() {
        return ResponseEntity.ok(docenteServices.listarDoc());
    }

    @Operation(summary = "Consultar docente por ID", description = "Obtiene un docente mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Docente encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DocenteDto.class))),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DocenteDto> buscarPorId(
            @Parameter(description = "ID del docente", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(docenteServices.buscarPorId(id));
    }

    @Operation(summary = "Actualizar docente", description = "Actualiza los datos de un docente existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Docente actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = DocenteDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<DocenteDto> actualizar(
            @Parameter(description = "ID del docente", example = "1", required = true) @PathVariable Long id,
            @Valid @RequestBody DocenteDto dto) {
        return ResponseEntity.ok(docenteServices.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar docente", description = "Elimina un docente mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Docente eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del docente", example = "1", required = true) @PathVariable Long id) {
        docenteServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}