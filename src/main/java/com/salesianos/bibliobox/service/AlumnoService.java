package com.salesianos.bibliobox.service;

import com.salesianos.bibliobox.model.Alumno;
import com.salesianos.bibliobox.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Servicio que contiene la logica de negocio de Alumno
@Service
public class AlumnoService {

    // Inyeccion de dependencia sobre la instancia (no en constructor)
    @Autowired
    private AlumnoRepository alumnoRepository;

    // Devuelve la lista de todos los alumnos
    public List<Alumno> findAll() {
        return alumnoRepository.findAll();
    }

    // Busca un alumno por su id
    public Optional<Alumno> findById(Long id) {
        return alumnoRepository.findById(id);
    }

    // Guarda un alumno nuevo o actualiza uno existente
    public Alumno save(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    // Elimina el alumno con el id indicado
    public void deleteById(Long id) {
        alumnoRepository.deleteById(id);
    }

    // Obtiene la agrupacion de alumnos por curso para graficos
    public List<Object[]> countByCurso() {
        return alumnoRepository.countByCurso();
    }
}