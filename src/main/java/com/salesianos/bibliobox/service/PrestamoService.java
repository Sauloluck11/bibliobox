package com.salesianos.bibliobox.service;

import com.salesianos.bibliobox.model.Prestamo;
import com.salesianos.bibliobox.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Servicio que contiene la logica de negocio de Prestamo
@Service
public class PrestamoService {

    // Inyeccion de dependencia sobre la instancia (no en constructor)
    @Autowired
    private PrestamoRepository prestamoRepository;

    // Devuelve la lista de todos los prestamos
    public List<Prestamo> findAll() {
        return prestamoRepository.findAll();
    }

    // Busca un prestamo por su id
    public Optional<Prestamo> findById(Long id) {
        return prestamoRepository.findById(id);
    }

    // Guarda un prestamo nuevo o actualiza uno existente
    public Prestamo save(Prestamo prestamo) {
        return prestamoRepository.save(prestamo);
    }

    // Elimina el prestamo con el id indicado
    public void deleteById(Long id) {
        prestamoRepository.deleteById(id);
    }

    // Cuenta prestamos por estado (devuelto/no devuelto)
    public Long countByDevuelto(boolean devuelto) {
        return prestamoRepository.countByDevuelto(devuelto);
    }

    // Obtiene prestamos agrupados por mes
    public List<Object[]> countByMonth() {
        return prestamoRepository.countByMonth();
    }

    // Obtiene top 5 alumnos con mas prestamos
    public List<Object[]> topAlumnosConMasPrestamos() {
        return prestamoRepository.topAlumnosConMasPrestamos();
    }
}