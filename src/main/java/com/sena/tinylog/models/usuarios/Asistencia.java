package com.sena.tinylog.models.usuarios;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
<<<<<<< HEAD
<<<<<<< HEAD


=======
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
>>>>>>> 00d99e9ee5f9be39732f35d21d38d9b31080ba9a
=======
>>>>>>> 62a34f716f2c06d13a2de3cf348ff67088a16082
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "asistencias",
    uniqueConstraints = @UniqueConstraint(columnNames = {"estudiante_id", "fecha"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "estudiante_id", nullable = false)
    private Long estudianteId;

    @Column(name = "estudiante_nombre", nullable = false, length = 120)
    private String estudianteNombre;

    @Column(name = "docente_id", nullable = false)
    private Long docenteId;

    @Column(nullable = false)
    private LocalDate fecha;

<<<<<<< HEAD

    @Column(nullable = false, length = 20)
    private String estadoEstudiante;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoAsistencia estado;

=======
>>>>>>> 62a34f716f2c06d13a2de3cf348ff67088a16082
    @Column(length = 255)
    private String observacion;
}