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

import com.sena.tinylog.dtos.AcudienteDto;
import com.sena.tinylog.dtos.AcudienteDtoResponse;
import com.sena.tinylog.exceptions.ApiErrorResponse;
import com.sena.tinylog.services.AcudienteServices;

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
@RequestMapping("/api/acudientes")
@RequiredArgsConstructor
@Tag(name = "Acudientes", description = "Operaciones para la gestión de acudientes de los estudiantes")
public class AcudientesController {

    private final AcudienteServices acuser;

    @Operation(summary = "Registrar un nuevo acudiente", description = "Registra un nuevo acudiente en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Acudiente registrado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcudienteDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<AcudienteDtoResponse> guardar(@Valid @RequestBody AcudienteDto dto) {
        AcudienteDtoResponse acusave = acuser.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(acusave);
    }

    @Operation(summary = "Listar todos los acudientes", description = "Retorna todos los acudientes registrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AcudienteDtoResponse.class)))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping
    public ResponseEntity<List<AcudienteDtoResponse>> ListarTodos() {
        return ResponseEntity.ok(acuser.ListarTodos());
    }

    @Operation(summary = "Consultar acudiente por ID", description = "Obtiene un acudiente mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Acudiente encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcudienteDtoResponse.class))),
            @ApiResponse(responseCode = "404", description = "Acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AcudienteDtoResponse> buscarPorId(
            @Parameter(description = "ID del acudiente", example = "1", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(acuser.buscarPorId(id));
    }

    @Operation(summary = "Consultar acudiente por ID en el cuerpo", description = "Obtiene un acudiente enviando su ID dentro del objeto DTO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Acudiente encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcudienteDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "ID no proporcionado"),
            @ApiResponse(responseCode = "404", description = "Acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/buscar")
    public ResponseEntity<AcudienteDtoResponse> BuscarporId2(@RequestBody AcudienteDto dto) {
        if (dto.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(acuser.buscarPorId(dto.getId()));
    }

    @Operation(summary = "Actualizar acudiente", description = "Actualiza los datos de un acudiente existente por su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Acudiente actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcudienteDtoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AcudienteDtoResponse> actualizar(
            @Parameter(description = "ID del acudiente", example = "1", required = true) @PathVariable Long id,
            @Valid @RequestBody AcudienteDto dto) {
        AcudienteDtoResponse acudienteActualizado = acuser.actualizar(id, dto);
        return ResponseEntity.ok(acudienteActualizado);
    }

    @Operation(summary = "Eliminar acudiente", description = "Elimina un acudiente mediante su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Acudiente eliminado correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Acudiente no encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del acudiente", example = "1", required = true) @PathVariable Long id) {
        acuser.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}