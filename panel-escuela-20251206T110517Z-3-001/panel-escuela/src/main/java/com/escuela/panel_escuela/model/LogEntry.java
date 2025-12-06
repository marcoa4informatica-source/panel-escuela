package com.escuela.panel_escuela.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class LogEntry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHora;
    private String usuario;     // Fijo "anonimo" si no hay login
    private String accion;      // CREATE / UPDATE / DELETE
    private String entidad;     // Profesor / Alumno
    @Column(length = 1000)
    private String detalle;
}
