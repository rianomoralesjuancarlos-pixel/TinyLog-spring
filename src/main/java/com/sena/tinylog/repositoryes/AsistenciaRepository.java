package com.sena.tinylog.repositoryes;



import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.usuarios.Asistencia;


public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
}