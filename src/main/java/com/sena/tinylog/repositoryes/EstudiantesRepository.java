package com.sena.tinylog.repositoryes;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.tinylog.models.usuarios.Estudiantes;

public interface EstudiantesRepository extends JpaRepository<Estudiantes, Long>  {

    List<Estudiantes> findByAcudienteId(Long acudienteId);

    List<Estudiantes> findByDocenteId(Long docenteId);

}
