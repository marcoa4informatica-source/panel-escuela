package com.escuela.panel_escuela.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Profesor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String nombre;

    @Email @NotBlank @Column(unique = true)
    private String email;

    private String departamento;

    // 1:N con Alumno
    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Alumno> alumnos = new ArrayList<>();
}

