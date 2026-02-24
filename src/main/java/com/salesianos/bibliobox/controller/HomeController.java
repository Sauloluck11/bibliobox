package com.salesianos.bibliobox.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Controlador que redirige la raiz a /alumnos
@Controller
public class HomeController {

    // GET / - Redirige a la lista de alumnos
    @GetMapping("/")
    public String home() {
        return "redirect:/alumnos";
    }
}