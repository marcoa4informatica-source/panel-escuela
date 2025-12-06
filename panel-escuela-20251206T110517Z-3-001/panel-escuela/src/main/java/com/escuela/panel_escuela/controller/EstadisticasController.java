package com.escuela.panel_escuela.controller;

import com.escuela.panel_escuela.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class EstadisticasController {
    private final ProfesorRepository profesorRepo;

    @GetMapping("/estadisticas")
    public String stats(Model model){
        // Ejemplo: cuantos por departamento (simple)
        String[] departamentos = {"Matemáticas","Lengua","Inglés","Informática"};
        long[] conteos = new long[departamentos.length];
        for (int i=0;i<departamentos.length;i++){
            conteos[i] = profesorRepo.countByDepartamento(departamentos[i]);
        }
        model.addAttribute("departamentos", departamentos);
        model.addAttribute("conteos", conteos);
        return "profesores/estadisticas";
    }


    // Ruta que corresponde con la plantilla que acabamos de crear
    @GetMapping("/profesores/estadisticas")
    public String estadisticasProfesores() {
        return "profesores/estadisticas"; // <-- coincide con templates/profesores/estadisticas.html
    }
}
