package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.model.Alumno;
import com.salesianos.bibliobox.model.Prestamo;
import com.salesianos.bibliobox.service.PrestamoService;

import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// E2E2: Test de flujo de prestamo con validacion de regla de negocio
@ExtendWith(MockitoExtension.class)
class PrestamoRestControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PrestamoService prestamoService;

    @InjectMocks
    private PrestamoRestController prestamoRestController;

    private ObjectMapper objectMapper = new ObjectMapper();
    // E2E2: Caso invalido - devuelto=true sin fechaDevolucion debe retornar 400
    @Test
    @DisplayName("E2E2: POST con devuelto=true sin fechaDevolucion debe retornar 400 Bad Request")
    void testPrestamoInvalidoDevueltoSinFecha() throws Exception {
        // Configurar MockMvc
        mockMvc = MockMvcBuilders.standaloneSetup(prestamoRestController).build();

        // Crear alumno
        Alumno alumno = new Alumno("Luis", "2ºESO-B", "luis@test.com");
        alumno.setId(1L);

        // Crear prestamo invalido: devuelto=true pero sin fechaDevolucion
        Prestamo prestamoInvalido = new Prestamo("Don Quijote", LocalDate.of(2024, 1, 10), alumno);
        prestamoInvalido.setDevuelto(true);
        prestamoInvalido.setFechaDevolucion(null); // Esto es invalido

        // Intentar crear el prestamo via POST - debe retornar 400
        mockMvc.perform(post("/api/prestamos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(prestamoInvalido)))
                .andExpect(status().isBadRequest());
    }
}