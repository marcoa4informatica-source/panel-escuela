package com.escuela.panel_escuela.controller;

import com.escuela.panel_escuela.model.*;
import com.escuela.panel_escuela.repository.*;
import com.escuela.panel_escuela.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

import java.util.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/profesores")
public class ProfesorController {

    private final ProfesorRepository profesorRepo;
    private final AlumnoRepository alumnoRepo;
    private final ExportService exportService;
    private final LogEntryRepository logRepo;

    // GET /entidad1 - listado paginado
    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page,
                         @RequestParam(defaultValue = "5") int size,
                         Model model){
        Pageable pageable = PageRequest.of(page, size, Sort.by("nombre").ascending());
        Page<Profesor> pagina = profesorRepo.findAll(pageable);
        model.addAttribute("pagina", pagina);
        return "profesores/lista";
    }

    // GET /entidad1/nuevo - formulario
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("profesor", new Profesor());
        return "profesores/nuevo";
    }

    // POST /entidad1/crear - procesar creación
    @PostMapping("/crear")
    public String crear(@Valid @ModelAttribute Profesor profesor, BindingResult br, Model model){
        if (br.hasErrors()) return "profesores/nuevo";
        profesorRepo.save(profesor);
        logRepo.save(LogEntry.builder().accion("CREATE").entidad("Profesor").usuario("anonimo")
                .detalle("Creado profesor " + profesor.getNombre()).fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/profesores";
    }

    // GET /entidad1/editar/{id}
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        Profesor p = profesorRepo.findById(id).orElseThrow();
        model.addAttribute("profesor", p);
        return "profesores/editar";
    }

    // POST /entidad1/modificar
    @PostMapping("/modificar")
    public String modificar(@Valid @ModelAttribute Profesor profesor, BindingResult br){
        if (br.hasErrors()) return "profesores/editar";
        profesorRepo.save(profesor);
        logRepo.save(LogEntry.builder().accion("UPDATE").entidad("Profesor").usuario("anonimo")
                .detalle("Modificado profesor " + profesor.getId()).fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/profesores";
    }

    // GET /entidad1/eliminar/{id} - con confirmación (usamos modal en la vista)
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){
        profesorRepo.deleteById(id);
        logRepo.save(LogEntry.builder().accion("DELETE").entidad("Profesor").usuario("anonimo")
                .detalle("Eliminado profesor " + id).fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/profesores";
    }

    // GET /entidad1/detalle/{id} - vista detallada especial
    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model){
        Profesor profesor = profesorRepo.findById(id).orElseThrow();
        List<Alumno> alumnos = profesor.getAlumnos(); // solo los suyos
        model.addAttribute("profesor", profesor);
        model.addAttribute("alumnos", alumnos);
        model.addAttribute("nuevoAlumno", new Alumno()); // para botón añadir rápido
        return "profesores/detalle";
    }

    // Añadir alumno directamente desde el detalle del profesor
    @PostMapping("/{id}/alumnos/crear")
    public String crearAlumnoAsociado(@PathVariable Long id, @ModelAttribute Alumno nuevoAlumno){
        Profesor prof = profesorRepo.findById(id).orElseThrow();
        nuevoAlumno.setProfesor(prof);
        alumnoRepo.save(nuevoAlumno);
        logRepo.save(LogEntry.builder().accion("CREATE").entidad("Alumno").usuario("anonimo")
                .detalle("Creado alumno " + nuevoAlumno.getNombre() + " para profesor " + id)
                .fechaHora(java.time.LocalDateTime.now()).build());
        return "redirect:/profesores/detalle/" + id;
    }

    // Exportar CSV
    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportCsv(){
        byte[] data = exportService.exportProfesoresCsv(profesorRepo.findAll());
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profesores.csv")
            .contentType(MediaType.parseMediaType("text/csv"))
            .body(data);
    }

    // Exportar PDF
    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportPdf(){
        byte[] data = exportService.exportProfesoresPdf(profesorRepo.findAll());
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profesores.pdf")
            .contentType(MediaType.APPLICATION_PDF)
            .body(data);
    }
}
