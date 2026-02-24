package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.model.Prestamo;
import com.salesianos.bibliobox.service.PrestamoService;
import com.salesianos.bibliobox.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

// Controlador MVC que gestiona las peticiones HTTP de Prestamo
@Controller
@RequestMapping("/prestamos")
public class PrestamoController {

    // Inyeccion de dependencia sobre la instancia (no en constructor)
    @Autowired
    private PrestamoService prestamoService;

    @Autowired
    private AlumnoService alumnoService;

    // GET /prestamos - Muestra la lista de todos los prestamos
    @GetMapping
    public String listarPrestamos(Model model) {
        model.addAttribute("prestamos", prestamoService.findAll());
        return "prestamos/lista";
    }

    // GET /prestamos/nuevo - Muestra el formulario para crear un prestamo
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("prestamo", new Prestamo());
        model.addAttribute("alumnos", alumnoService.findAll());
        model.addAttribute("titulo", "Nuevo Préstamo");
        return "prestamos/formulario";
    }

    // GET /prestamos/editar/{id} - Muestra el formulario para editar un prestamo
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Prestamo prestamo = prestamoService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Préstamo no encontrado: " + id));
        model.addAttribute("prestamo", prestamo);
        model.addAttribute("alumnos", alumnoService.findAll());
        model.addAttribute("titulo", "Editar Préstamo");
        return "prestamos/formulario";
    }

    // POST /prestamos/guardar - Guarda un prestamo nuevo o actualiza uno existente
    @PostMapping("/guardar")
    public String guardarPrestamo(@Valid @ModelAttribute Prestamo prestamo,
                                  BindingResult result,
                                  Model model) {
        // Validacion de regla de negocio: si devuelto=true, fechaDevolucion es obligatoria
        if (prestamo.isDevuelto() && prestamo.getFechaDevolucion() == null) {
            result.rejectValue("fechaDevolucion", "error.prestamo",
                    "La fecha de devolución es obligatoria si el libro está devuelto");
        }

        // Validacion: fechaDevolucion >= fechaPrestamo
        if (prestamo.getFechaDevolucion() != null &&
            prestamo.getFechaPrestamo() != null &&
            prestamo.getFechaDevolucion().isBefore(prestamo.getFechaPrestamo())) {
            result.rejectValue("fechaDevolucion", "error.prestamo",
                    "La fecha de devolución debe ser posterior o igual a la fecha de préstamo");
        }

        if (result.hasErrors()) {
            model.addAttribute("alumnos", alumnoService.findAll());
            model.addAttribute("titulo", prestamo.getId() == null ? "Nuevo Préstamo" : "Editar Préstamo");
            return "prestamos/formulario";
        }

        prestamoService.save(prestamo);
        return "redirect:/prestamos";
    }

    // GET /prestamos/eliminar/{id} - Elimina un prestamo
    @GetMapping("/eliminar/{id}")
    public String eliminarPrestamo(@PathVariable Long id) {
        prestamoService.deleteById(id);
        return "redirect:/prestamos";
    }
}