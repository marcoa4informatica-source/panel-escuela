package com.escuela.panel_escuela.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/index"})
    public String home() {
        // Llévalo donde prefieras arrancar la app:
        return "redirect:/profesores"; // o "redirect:/alumnos"
    }
}
   