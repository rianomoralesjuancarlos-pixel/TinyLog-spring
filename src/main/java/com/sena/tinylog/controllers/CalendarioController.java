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
import com.sena.tinylog.services.CalendarioServices;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/calendario")
@RequiredArgsConstructor
public class CalendarioController {

    private final CalendarioServices calendarioDirService;

    @GetMapping
    public ResponseEntity<List<CalendarioDto>> listar() {
        return ResponseEntity.ok(calendarioDirService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CalendarioDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(calendarioDirService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<CalendarioDto> agregar(@RequestBody CalendarioDto dto) {
        CalendarioDto creada = calendarioDirService.agregar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CalendarioDto> editar(
            @PathVariable Long id,
            @RequestBody CalendarioDto dto) {
        CalendarioDto actualizada = calendarioDirService.editar(id, dto);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        calendarioDirService.eliminar(id);
        return ResponseEntity.ok("Calendario con id :" + id + " Eliminado correctamente");
    }
}
