package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.model.Alumno;
import com.salesianos.bibliobox.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

// Controlador MVC que gestiona las peticiones HTTP de Alumno
@Controller
@RequestMapping("/alumnos")
public class AlumnoController {

    // Inyeccion de dependencia sobre la instancia (no en constructor)
    @Autowired
    private AlumnoService alumnoService;

    // GET /alumnos - Muestra la lista de todos los alumnos
    @GetMapping
    public String listarAlumnos(Model model) {
        model.addAttribute("alumnos", alumnoService.findAll());
        return "alumnos/lista";
    }

    // GET /alumnos/nuevo - Muestra el formulario para crear un alumno
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("alumno", new Alumno());
        model.addAttribute("titulo", "Nuevo Alumno");
        return "alumnos/formulario";
    }

    // GET /alumnos/editar/{id} - Muestra el formulario para editar un alumno
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Alumno alumno = alumnoService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Alumno no encontrado: " + id));
        model.addAttribute("alumno", alumno);
        model.addAttribute("titulo", "Editar Alumno");
        return "alumnos/formulario";
    }

    // POST /alumnos/guardar - Guarda un alumno nuevo o actualiza uno existente
    @PostMapping("/guardar")
    public String guardarAlumno(@Valid @ModelAttribute Alumno alumno,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("titulo", alumno.getId() == null ? "Nuevo Alumno" : "Editar Alumno");
            return "alumnos/formulario";
        }
        alumnoService.save(alumno);
        return "redirect:/alumnos";
    }

    // GET /alumnos/eliminar/{id} - Elimina un alumno
    @GetMapping("/eliminar/{id}")
    public String eliminarAlumno(@PathVariable Long id) {
        alumnoService.deleteById(id);
        return "redirect:/alumnos";
    }
}