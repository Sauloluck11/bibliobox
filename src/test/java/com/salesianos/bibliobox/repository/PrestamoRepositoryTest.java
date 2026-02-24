package com.salesianos.bibliobox.repository;

import com.salesianos.bibliobox.model.Alumno;
import com.salesianos.bibliobox.model.Prestamo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

// IT2: Test de integracion del repositorio de prestamos
@DataJpaTest
@ActiveProfiles("test")
class PrestamoRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private PrestamoRepository prestamoRepository;

    // IT2: Contar prestamos por estado (devuelto/no devuelto)
    @Test
    @DisplayName("IT2: Debe contar prestamos devueltos y no devueltos")
    void testCountByDevuelto() {
        // Crear alumno
        Alumno alumno = new Alumno("Ana", "3ºESO-C", "ana@test.com");
        entityManager.persist(alumno);

        // Crear prestamos
        Prestamo p1 = new Prestamo("Libro 1", LocalDate.now(), alumno);
        p1.setDevuelto(true);
        p1.setFechaDevolucion(LocalDate.now());

        Prestamo p2 = new Prestamo("Libro 2", LocalDate.now(), alumno);
        p2.setDevuelto(false);

        Prestamo p3 = new Prestamo("Libro 3", LocalDate.now(), alumno);
        p3.setDevuelto(false);

        entityManager.persist(p1);
        entityManager.persist(p2);
        entityManager.persist(p3);
        entityManager.flush();

        // Ejecutar consultas
        Long devueltos = prestamoRepository.countByDevuelto(true);
        Long noDevueltos = prestamoRepository.countByDevuelto(false);

        // Verificar resultados
        assertEquals(1L, devueltos);
        assertEquals(2L, noDevueltos);
    }
}