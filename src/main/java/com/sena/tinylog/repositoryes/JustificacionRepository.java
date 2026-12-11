package com.sena.tinylog.repositoryes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.Justificacion;

public interface JustificacionRepository extends JpaRepository<Justificacion, Long> {

    List<Justificacion> findByAcudienteId(Long acudienteId);

    List<Justificacion> findByDocenteId(Long docenteId);
}