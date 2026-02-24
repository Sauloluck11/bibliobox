package com.salesianos.bibliobox.repository;

import com.salesianos.bibliobox.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositorio JPA para Alumno
@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    
    // Consulta personalizada: agrupar alumnos por curso y contar
    @Query("SELECT a.curso, COUNT(a) FROM Alumno a GROUP BY a.curso")
    List<Object[]> countByCurso();
}