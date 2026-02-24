package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.model.Prestamo;
import com.salesianos.bibliobox.service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST Controller para la API de Prestamos
@RestController
@RequestMapping("/api/prestamos")
public class PrestamoRestController {

    // Inyeccion de dependencia sobre la instancia
    @Autowired
    private PrestamoService prestamoService;

    // GET /api/prestamos - Obtener todos los prestamos
    @GetMapping
    public List<Prestamo> getAllPrestamos() {
        return prestamoService.findAll();
    }

    // GET /api/prestamos/{id} - Obtener un prestamo por id
    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> getPrestamoById(@PathVariable Long id) {
        return prestamoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/prestamos - Crear un nuevo prestamo
    @PostMapping
    public ResponseEntity<?> createPrestamo(@Valid @RequestBody Prestamo prestamo) {
        // Validacion: si devuelto=true, fechaDevolucion es obligatoria
        if (prestamo.isDevuelto() && prestamo.getFechaDevolucion() == null) {
            return ResponseEntity.badRequest()
                    .body("La fecha de devolución es obligatoria si el libro está devuelto");
        }

        // Validacion: fechaDevolucion >= fechaPrestamo
        if (prestamo.getFechaDevolucion() != null &&
            prestamo.getFechaPrestamo() != null &&
            prestamo.getFechaDevolucion().isBefore(prestamo.getFechaPrestamo())) {
            return ResponseEntity.badRequest()
                    .body("La fecha de devolución debe ser posterior o igual a la fecha de préstamo");
        }

        Prestamo saved = prestamoService.save(prestamo);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/prestamos/{id} - Actualizar un prestamo existente
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePrestamo(@PathVariable Long id,
                                           @Valid @RequestBody Prestamo prestamo) {
        // Validacion: si devuelto=true, fechaDevolucion es obligatoria
        if (prestamo.isDevuelto() && prestamo.getFechaDevolucion() == null) {
            return ResponseEntity.badRequest()
                    .body("La fecha de devolución es obligatoria si el libro está devuelto");
        }

        // Validacion: fechaDevolucion >= fechaPrestamo
        if (prestamo.getFechaDevolucion() != null &&
            prestamo.getFechaPrestamo() != null &&
            prestamo.getFechaDevolucion().isBefore(prestamo.getFechaPrestamo())) {
            return ResponseEntity.badRequest()
                    .body("La fecha de devolución debe ser posterior o igual a la fecha de préstamo");
        }

        return prestamoService.findById(id)
                .map(existing -> {
                    prestamo.setId(id);
                    Prestamo updated = prestamoService.save(prestamo);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/prestamos/{id} - Eliminar un prestamo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrestamo(@PathVariable Long id) {
        if (prestamoService.findById(id).isPresent()) {
            prestamoService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}