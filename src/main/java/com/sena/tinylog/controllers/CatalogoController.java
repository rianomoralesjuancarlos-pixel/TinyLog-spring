package com.sena.tinylog.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.tinylog.models.Barrio;
import com.sena.tinylog.models.Ciudad;
import com.sena.tinylog.repositoryes.BarrioRepository;
import com.sena.tinylog.repositoryes.CiudadRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogoController {

    private final CiudadRepository ciudadRepository;
    private final BarrioRepository barrioRepository;

    @GetMapping("/ciudad")
    public List<Ciudad> ciudades() {
        return ciudadRepository.findAll();
    }

    @GetMapping("/barrio")
    public List<Barrio> barrios() {
        return barrioRepository.findAll();
    }
}