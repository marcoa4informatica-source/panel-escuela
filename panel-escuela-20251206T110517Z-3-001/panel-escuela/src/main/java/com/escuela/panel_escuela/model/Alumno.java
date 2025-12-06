package com.escuela.panel_escuela.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Alumno {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String nombre;

    @Email @NotBlank
    private String email;

    private LocalDate fechaNacimiento;

    @DecimalMin("0.0") @DecimalMax("10.0")
    private Double notaMedia;

    // Muchos alumnos pertenecen a 1 profesor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profesor_id")
    private Profesor profesor;
}
  
