package com.sena.tinylog.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.tinylog.dtos.JustificacionDto;
import com.sena.tinylog.services.JustificacionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/justificaciones")
@RequiredArgsConstructor
public class JustificacionController {

    private final JustificacionService justificacionService;

    @PostMapping
    public ResponseEntity<JustificacionDto> crearJustificacion(@RequestBody JustificacionDto dto) {
        JustificacionDto creada = justificacionService.crearJustificacion(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping
    public ResponseEntity<List<JustificacionDto>> listarTodas() {
        return ResponseEntity.ok(justificacionService.listarTodas());
    }

    @GetMapping("/acudiente/{acudienteId}")
    public ResponseEntity<List<JustificacionDto>> listarPorAcudiente(@PathVariable Long acudienteId) {
        return ResponseEntity.ok(justificacionService.listarPorAcudiente(acudienteId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JustificacionDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(justificacionService.obtenerPorId(id));
    }
}