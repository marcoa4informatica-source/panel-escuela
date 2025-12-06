package com.escuela.panel_escuela.repository;


import com.escuela.panel_escuela.model.Profesor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {

    // 2 métodos findBy con varias condiciones
    List<Profesor> findByNombreContainingIgnoreCaseAndDepartamentoContainingIgnoreCase(String nombre, String departamento);
    List<Profesor> findByEmailContainingIgnoreCaseAndNombreContainingIgnoreCase(String email, String nombre);

    // 1 método con ordenación
    List<Profesor> findByDepartamentoOrderByNombreAsc(String departamento);

    // 1 conteo / agregación
    long countByDepartamento(String departamento);

    // 1 consulta con @Query (JPQL) con parámetro
    @Query("SELECT p FROM Profesor p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :texto, '%')) OR LOWER(p.email) LIKE LOWER(CONCAT('%', :texto, '%'))")
    Page<Profesor> buscarPorTexto(@Param("texto") String texto, Pageable pageable);
}
