package com.sena.tinylog.repositoryes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.usuarios.Asistencia;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {

    List<Asistencia> findByFecha(LocalDate fecha);

    List<Asistencia> findByEstudianteId(Long estudianteId);

    List<Asistencia> findByDocenteIdAndFecha(Long docenteId, LocalDate fecha);

    boolean existsByEstudianteIdAndFecha(Long estudianteId, LocalDate fecha);

    Optional<Asistencia> findByEstudianteIdAndFecha(Long estudianteId, LocalDate fecha);
}