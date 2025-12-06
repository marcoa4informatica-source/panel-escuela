package com.escuela.panel_escuela.repository;

import com.escuela.panel_escuela.model.Alumno;
import com.escuela.panel_escuela.model.Profesor;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {

    // 2 métodos para borrar por condiciones
    long deleteByNotaMediaLessThan(Double nota);
    long deleteByProfesorId(Long profesorId);

    // 1 método de búsqueda con filtros
    Page<Alumno> findByNombreContainingIgnoreCaseAndNotaMediaBetween(String nombre, Double min, Double max, Pageable pageable);

    // 1 consulta personalizada con @Query
    @Query("SELECT a FROM Alumno a WHERE (:profesor IS NULL OR a.profesor = :profesor) AND (:desde IS NULL OR a.fechaNacimiento >= :desde) AND (:hasta IS NULL OR a.fechaNacimiento <= :hasta)")
    Page<Alumno> filtroAvanzado(@Param("profesor") Profesor profesor,
                                @Param("desde") LocalDate desde,
                                @Param("hasta") LocalDate hasta,
                                Pageable pageable);
}
