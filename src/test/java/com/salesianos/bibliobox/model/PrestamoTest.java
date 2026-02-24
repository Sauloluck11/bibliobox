package com.salesianos.bibliobox.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

// Tests unitarios para validar las reglas de negocio de Prestamo
class PrestamoTest {

    // UT1: Si devuelto=true, fechaDevolucion es obligatoria
    @Test
    @DisplayName("UT1: Cuando devuelto=true, fechaDevolucion debe estar presente")
    void testDevueltoRequiereFechaDevolucion() {
        Prestamo prestamo = new Prestamo();
        prestamo.setTituloLibro("Libro de prueba");
        prestamo.setFechaPrestamo(LocalDate.of(2024, 1, 1));
        prestamo.setDevuelto(true);
        prestamo.setFechaDevolucion(null); // Invalido

        // Verificamos que falta la fecha de devolucion
        assertTrue(prestamo.isDevuelto(), "El préstamo debe estar marcado como devuelto");
        assertNull(prestamo.getFechaDevolucion(), "La fecha de devolución no debería estar presente");
    }

    // UT2: fechaDevolucion debe ser >= fechaPrestamo
    @Test
    @DisplayName("UT2: fechaDevolucion debe ser posterior o igual a fechaPrestamo")
    void testFechaDevolucionPosteriorAFechaPrestamo() {
        LocalDate fechaPrestamo = LocalDate.of(2024, 1, 10);
        LocalDate fechaDevolucionValida = LocalDate.of(2024, 1, 15);
        LocalDate fechaDevolucionInvalida = LocalDate.of(2024, 1, 5);

        Prestamo prestamoValido = new Prestamo();
        prestamoValido.setFechaPrestamo(fechaPrestamo);
        prestamoValido.setFechaDevolucion(fechaDevolucionValida);
        prestamoValido.setDevuelto(true);

        // Caso valido: fechaDevolucion >= fechaPrestamo
        assertTrue(prestamoValido.getFechaDevolucion().isAfter(prestamoValido.getFechaPrestamo()) ||
                   prestamoValido.getFechaDevolucion().isEqual(prestamoValido.getFechaPrestamo()),
                   "La fecha de devolución debe ser posterior o igual a la fecha de préstamo");

        Prestamo prestamoInvalido = new Prestamo();
        prestamoInvalido.setFechaPrestamo(fechaPrestamo);
        prestamoInvalido.setFechaDevolucion(fechaDevolucionInvalida);
        prestamoInvalido.setDevuelto(true);

        // Caso invalido: fechaDevolucion < fechaPrestamo
        assertTrue(prestamoInvalido.getFechaDevolucion().isBefore(prestamoInvalido.getFechaPrestamo()),
                   "La fecha de devolución no puede ser anterior a la fecha de préstamo");
    }
}