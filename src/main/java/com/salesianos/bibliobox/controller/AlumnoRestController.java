package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.model.Alumno;
import com.salesianos.bibliobox.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST Controller para la API de Alumnos
@RestController
@RequestMapping("/api/alumnos")
public class AlumnoRestController {

    // Inyeccion de dependencia sobre la instancia
    @Autowired
    private AlumnoService alumnoService;

    // GET /api/alumnos - Obtener todos los alumnos
    @GetMapping
    public List<Alumno> getAllAlumnos() {
        return alumnoService.findAll();
    }

    // GET /api/alumnos/{id} - Obtener un alumno por id
    @GetMapping("/{id}")
    public ResponseEntity<Alumno> getAlumnoById(@PathVariable Long id) {
        return alumnoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/alumnos - Crear un nuevo alumno
    @PostMapping
    public ResponseEntity<Alumno> createAlumno(@Valid @RequestBody Alumno alumno) {
        Alumno saved = alumnoService.save(alumno);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/alumnos/{id} - Actualizar un alumno existente
    @PutMapping("/{id}")
    public ResponseEntity<Alumno> updateAlumno(@PathVariable Long id,
                                               @Valid @RequestBody Alumno alumno) {
        return alumnoService.findById(id)
                .map(existing -> {
                    alumno.setId(id);
                    Alumno updated = alumnoService.save(alumno);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/alumnos/{id} - Eliminar un alumno
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlumno(@PathVariable Long id) {
        if (alumnoService.findById(id).isPresent()) {
            alumnoService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}