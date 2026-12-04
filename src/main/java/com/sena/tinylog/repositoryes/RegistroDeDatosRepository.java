package com.sena.tinylog.repositoryes;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.usuarios.RegistroDeDatos;



public interface RegistroDeDatosRepository extends JpaRepository<RegistroDeDatos, Long> {

    List<RegistroDeDatos> findByEstudianteId(Long estudianteId);

    Optional<RegistroDeDatos> findFirstByEstudianteIdOrderByIdDesc(Long estudianteId);

    List<RegistroDeDatos> findByAcudienteId(Long acudienteId);
}