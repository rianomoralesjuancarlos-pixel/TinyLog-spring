package com.sena.tinylog.repositoryes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.usuarios.Asistencia;
import com.sena.tinylog.models.usuarios.EstadoAsistencia;


public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {

    List<Asistencia> findByFechaOrderByEstudianteNombreAsc(LocalDate fecha);

    List<Asistencia> findByFechaBetweenOrderByFechaAscEstudianteNombreAsc(
            LocalDate fechaInicio,
            LocalDate fechaFin
    );

    Optional<Asistencia> findByEstudianteIdAndFecha(Long estudianteId, LocalDate fecha);


    long countByFechaBetweenAndEstadoEstudiante(
            LocalDate fechaInicio,
            LocalDate fechaFin,
            String estadoEstudiante

    long countByFechaBetweenAndEstado(
            LocalDate fechaInicio,
            LocalDate fechaFin,
            EstadoAsistencia estado
    );
}