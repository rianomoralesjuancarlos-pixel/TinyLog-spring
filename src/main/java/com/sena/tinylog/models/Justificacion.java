package com.sena.tinylog.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.sena.tinylog.models.usuarios.Acudiente;
import com.sena.tinylog.models.usuarios.Docente;
// Ajusta este import si tu entidad Estudiante está en otro paquete (ej. com.sena.tinylog.models.usuarios.Estudiante)
import com.sena.tinylog.models.usuarios.Estudiantes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "justificaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Justificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_ausencia", nullable = false)
    private LocalDate fechaAusencia;

    @Column(nullable = false, length = 120)
    private String motivo;

    @Column(nullable = false, length = 1000)
    private String descripcion;

    @Builder.Default
    @Column(nullable = false, length = 30)
    private String estado = "PENDIENTE";

    @Column(name = "fecha_revision")
    private LocalDateTime fechaRevision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "docente_id")
    private Docente docente;

    @Builder.Default
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "acudiente_id", nullable = false)
    private Acudiente acudiente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id")
    private Estudiantes estudiante;
}