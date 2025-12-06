package com.escuela.panel_escuela.controller;

import com.escuela.panel_escuela.model.*;
import com.escuela.panel_escuela.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class BusquedaController {

    private final ProfesorRepository profesorRepo;
    private final AlumnoRepository alumnoRepo;

    @GetMapping("/busqueda")
    public String vistaBusqueda(Model model){
        model.addAttribute("profesores", profesorRepo.findAll());
        return "alumnos/busqueda"; // re-usa carpeta si prefieres
    }

    @GetMapping("/busqueda/ibros")
    public String buscarAlumnos(@RequestParam(required = false) Long profesorId,
                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "5") int size,
                                Model model){
        Profesor p = (profesorId == null ? null : profesorRepo.findById(profesorId).orElse(null));
        Page<Alumno> pagina = alumnoRepo.filtroAvanzado(p, desde, hasta, PageRequest.of(page, size));
        model.addAttribute("pagina", pagina);
        model.addAttribute("profesores", profesorRepo.findAll());
        model.addAttribute("profesorId", profesorId);
        model.addAttribute("desde", desde);
        model.addAttribute("hasta", hasta);
        return "alumnos/lista";
    }
}
