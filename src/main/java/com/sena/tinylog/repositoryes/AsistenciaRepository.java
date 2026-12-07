package com.sena.tinylog.repositoryes;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.usuarios.Asistencia;
import com.sena.tinylog.models.usuarios.EstadoAsistencia;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
<<<<<<< HEAD

    List<Asistencia> findByFecha(LocalDate fecha);

    List<Asistencia> findByEstudianteId(Long estudianteId);

    List<Asistencia> findByDocenteIdAndFecha(Long docenteId, LocalDate fecha);

    Optional<Asistencia> findByEstudianteIdAndFecha(Long estudianteId, LocalDate fecha);

<<<<<<< HEAD
    boolean existsByEstudianteIdAndFecha(Long estudianteId, LocalDate fecha);
=======

    long countByFechaBetweenAndEstadoEstudiante(
            LocalDate fechaInicio,
            LocalDate fechaFin,
            String estadoEstudiante

    long countByFechaBetweenAndEstado(
            LocalDate fechaInicio,
            LocalDate fechaFin,
            EstadoAsistencia estado
    );
>>>>>>> 00d99e9ee5f9be39732f35d21d38d9b31080ba9a
=======
>>>>>>> 62a34f716f2c06d13a2de3cf348ff67088a16082
}