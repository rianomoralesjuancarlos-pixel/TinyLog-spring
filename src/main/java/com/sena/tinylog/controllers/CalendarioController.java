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

import com.sena.tinylog.dtos.CalendarioDto;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.CalendarioServices;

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
@RequestMapping("/api/calendario")
@RequiredArgsConstructor
@Tag(name = "Calendario", description = "Operaciones para la gestión de eventos del calendario institucional")
public class CalendarioController {

    private final CalendarioServices calendarioDirService;

    @Operation(summary = "Listar eventos del calendario", description = "Retorna todos los eventos registrados en el calendario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CalendarioDto.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<CalendarioDto>> listar() {
        return ResponseEntity.ok(calendarioDirService.listar());
    }

    @Operation(summary = "Consultar evento por ID", description = "Obtiene un evento del calendario mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Evento encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CalendarioDto.class))),
            @ApiResponse(responseCode = "404", description = "Evento no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CalendarioDto> buscarPorId(
            @Parameter(description = "ID del evento", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(calendarioDirService.buscarPorId(id));
    }

    @Operation(summary = "Crear evento en el calendario", description = "Registra un nuevo evento en el calendario institucional.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Evento creado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CalendarioDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<CalendarioDto> agregar(@Valid @RequestBody CalendarioDto dto) {
        CalendarioDto creada = calendarioDirService.agregar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @Operation(summary = "Editar evento del calendario", description = "Actualiza los datos de un evento existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Evento actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CalendarioDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Evento no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CalendarioDto> editar(
            @Parameter(description = "ID del evento", example = "1", required = true) @PathVariable Long id,
            @Valid @RequestBody CalendarioDto dto) {
        CalendarioDto actualizada = calendarioDirService.editar(id, dto);
        return ResponseEntity.ok(actualizada);
    }

    @Operation(summary = "Eliminar evento del calendario", description = "Elimina un evento del calendario mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Evento eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Evento no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del evento", example = "1", required = true) @PathVariable Long id) {
        calendarioDirService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}