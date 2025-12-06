package com.escuela.panel_escuela.controller;

import com.escuela.panel_escuela.model.*;
import com.escuela.panel_escuela.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/alumnos")
public class AlumnoController {

    private final AlumnoRepository alumnoRepo;
    private final ProfesorRepository profesorRepo;
    private final LogEntryRepository logRepo;

    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {
        Page<Alumno> pagina = alumnoRepo.findAll(PageRequest.of(page, size, Sort.by("nombre")));
        model.addAttribute("pagina", pagina);
        return "alumnos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("alumno", new Alumno());
        model.addAttribute("profesores", profesorRepo.findAll());
        return "alumnos/nuevo";
    }

    @PostMapping("/crear")
    public String crear(@Valid @ModelAttribute Alumno alumno, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("profesores", profesorRepo.findAll());
            return "alumnos/nuevo";
        }
        if (alumno.getProfesor() != null && alumno.getProfesor().getId() != null) {
            alumno.setProfesor(profesorRepo.findById(alumno.getProfesor().getId()).orElse(null));
        }
        alumnoRepo.save(alumno);
        logRepo.save(LogEntry.builder().accion("CREATE").entidad("Alumno").usuario("anonimo")
                .detalle("Creado alumno " + alumno.getNombre()).fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/alumnos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("alumno", alumnoRepo.findById(id).orElseThrow());
        model.addAttribute("profesores", profesorRepo.findAll());
        return "alumnos/editar";
    }

    @PostMapping("/modificar")
    public String modificar(@Valid @ModelAttribute Alumno alumno, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("profesores", profesorRepo.findAll());
            return "alumnos/editar";
        }
        alumnoRepo.save(alumno);
        logRepo.save(LogEntry.builder().accion("UPDATE").entidad("Alumno").usuario("anonimo")
                .detalle("Modificado alumno " + alumno.getId()).fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/alumnos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        alumnoRepo.deleteById(id);
        logRepo.save(LogEntry.builder().accion("DELETE").entidad("Alumno").usuario("anonimo")
                .detalle("Eliminado alumno " + id).fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/alumnos";
    }

    // Asociar / desasociar con Profesor
    @PostMapping("/{alumnoId}/asociar/{profesorId}")
    public String asociar(@PathVariable Long alumnoId, @PathVariable Long profesorId) {
        Alumno a = alumnoRepo.findById(alumnoId).orElseThrow();
        a.setProfesor(profesorRepo.findById(profesorId).orElse(null));
        alumnoRepo.save(a);
        return "redirect:/alumnos";
    }

    @PostMapping("/{alumnoId}/desasociar")
    public String desasociar(@PathVariable Long alumnoId) {
        Alumno a = alumnoRepo.findById(alumnoId).orElseThrow();
        a.setProfesor(null);
        alumnoRepo.save(a);
        return "redirect:/alumnos";
    }
}
