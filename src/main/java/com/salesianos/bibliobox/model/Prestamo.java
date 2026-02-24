package com.salesianos.bibliobox.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

// Entidad JPA que mapea la tabla "prestamos" de MySQL
@Entity
@Table(name = "prestamos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Titulo del libro prestado (obligatorio)
    @NotBlank(message = "El título del libro es obligatorio")
    @Column(nullable = false)
    private String tituloLibro;

    // Fecha en que se realizo el prestamo (obligatorio)
    @NotNull(message = "La fecha de préstamo es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaPrestamo;

    // Indica si el libro ha sido devuelto (por defecto false)
    @Column(nullable = false)
    private boolean devuelto = false;

    // Fecha de devolucion (nullable, solo si devuelto=true)
    private LocalDate fechaDevolucion;

    // Relacion N:1 - Muchos prestamos pertenecen a un alumno
    @ManyToOne
    @JoinColumn(name = "alumno_id", nullable = false)
    @NotNull(message = "Debe seleccionar un alumno")
    private Alumno alumno;

    // Constructor vacio requerido por JPA
    public Prestamo() {
    }

    // Constructor con campos principales
    public Prestamo(String tituloLibro, LocalDate fechaPrestamo, Alumno alumno) {
        this.tituloLibro = tituloLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.alumno = alumno;
        this.devuelto = false;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    public void setDevuelto(boolean devuelto) {
        this.devuelto = devuelto;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }
}