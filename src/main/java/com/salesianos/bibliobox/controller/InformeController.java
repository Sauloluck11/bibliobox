package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.service.AlumnoService;
import com.salesianos.bibliobox.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

// Controlador que muestra los informes KPI con graficos Chart.js
@Controller
@RequestMapping("/informes")
public class InformeController {

    // Inyeccion de dependencias sobre las instancias
    @Autowired
    private AlumnoService alumnoService;

    @Autowired
    private PrestamoService prestamoService;

    // GET /informes - Muestra el panel de KPI con los graficos
    @GetMapping
    public String mostrarInformes(Model model) {
        // Datos para grafico 1: Alumnos por curso (bar chart)
        List<Object[]> alumnosPorCurso = alumnoService.countByCurso();
        model.addAttribute("alumnosPorCurso", alumnosPorCurso);

        // Datos para grafico 2: Prestamos por estado (pie chart)
        Long prestamosDevueltos = prestamoService.countByDevuelto(true);
        Long prestamosNoDevueltos = prestamoService.countByDevuelto(false);
        model.addAttribute("prestamosDevueltos", prestamosDevueltos);
        model.addAttribute("prestamosNoDevueltos", prestamosNoDevueltos);

        // Datos para grafico 3: Prestamos por mes (bar chart)
        List<Object[]> prestamosPorMes = prestamoService.countByMonth();
        model.addAttribute("prestamosPorMes", prestamosPorMes);

        // Datos para grafico 4: Top 5 alumnos con mas prestamos (radar chart)
        List<Object[]> topAlumnos = prestamoService.topAlumnosConMasPrestamos();
        model.addAttribute("topAlumnos", topAlumnos);

        return "informes/informe";
    }
}