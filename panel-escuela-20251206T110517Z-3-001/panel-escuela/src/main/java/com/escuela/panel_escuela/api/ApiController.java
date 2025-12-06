package com.escuela.panel_escuela.api;

import com.escuela.panel_escuela.model.*;
import com.escuela.panel_escuela.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ApiController {
    private final ProfesorRepository profesorRepo;
    private final AlumnoRepository alumnoRepo;

    @GetMapping("/profesores")
    public List<Profesor> profs(){ return profesorRepo.findAll(); }

    @PostMapping("/profesores")
    public Profesor crearP(@RequestBody Profesor p){ return profesorRepo.save(p); }

    @GetMapping("/alumnos")
    public List<Alumno> alums(){ return alumnoRepo.findAll(); }
}
