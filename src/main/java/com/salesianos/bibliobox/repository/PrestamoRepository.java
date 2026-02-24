package com.salesianos.bibliobox.repository;

import com.salesianos.bibliobox.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositorio JPA para Prestamo
@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    
    // Contar prestamos devueltos y no devueltos
    Long countByDevuelto(boolean devuelto);
    
    // Consulta personalizada: prestamos agrupados por mes
    @Query("SELECT MONTH(p.fechaPrestamo), YEAR(p.fechaPrestamo), COUNT(p) FROM Prestamo p GROUP BY YEAR(p.fechaPrestamo), MONTH(p.fechaPrestamo) ORDER BY YEAR(p.fechaPrestamo), MONTH(p.fechaPrestamo)")
    List<Object[]> countByMonth();
    
    // Top 5 alumnos con mas prestamos
    @Query("SELECT p.alumno.nombre, COUNT(p) FROM Prestamo p GROUP BY p.alumno ORDER BY COUNT(p) DESC")
    List<Object[]> topAlumnosConMasPrestamos();
}