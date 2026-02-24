package com.salesianos.bibliobox.repository;

import com.salesianos.bibliobox.model.Alumno;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// IT1: Test de integracion del repositorio de alumnos
@DataJpaTest
@ActiveProfiles("test")
class AlumnoRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AlumnoRepository alumnoRepository;

    // IT1: Consulta personalizada - agrupacion por curso
    @Test
    @DisplayName("IT1: Debe contar alumnos agrupados por curso")
    void testCountByCurso() {
        // Insertar datos de prueba
        Alumno a1 = new Alumno("Juan", "1ºESO-A", "juan@test.com");
        Alumno a2 = new Alumno("Maria", "1ºESO-A", "maria@test.com");
        Alumno a3 = new Alumno("Pedro", "2ºESO-B", "pedro@test.com");

        entityManager.persist(a1);
        entityManager.persist(a2);
        entityManager.persist(a3);
        entityManager.flush();

        // Ejecutar consulta
        List<Object[]> resultados = alumnoRepository.countByCurso();

        // Verificar resultados
        assertFalse(resultados.isEmpty());
        
        // Buscar conteo de 1ºESO-A
        long conteo1ESO = resultados.stream()
            .filter(r -> r[0].equals("1ºESO-A"))
            .mapToLong(r -> (Long) r[1])
            .sum();

        assertEquals(2, conteo1ESO);
    }
}