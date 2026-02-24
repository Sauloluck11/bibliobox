package com.salesianos.bibliobox.controller;

import com.salesianos.bibliobox.model.Alumno;
import com.salesianos.bibliobox.service.AlumnoService;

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

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

// E2E1: Test de flujo completo de creacion de alumno
@ExtendWith(MockitoExtension.class)
class AlumnoRestControllerTest {

    private MockMvc mockMvc;

    @Mock
    private AlumnoService alumnoService;

    @InjectMocks
    private AlumnoRestController alumnoRestController;

    private ObjectMapper objectMapper = new ObjectMapper();

    // E2E1: Flujo completo de creacion y verificacion de un alumno
    @Test
    @DisplayName("E2E1: Debe crear un alumno y verificar su existencia")
    void testCrearYVerificarAlumno() throws Exception {
        // Configurar MockMvc
        mockMvc = MockMvcBuilders.standaloneSetup(alumnoRestController).build();

        // Datos de prueba
        Alumno nuevoAlumno = new Alumno("Carlos", "4ºESO-A", "carlos@test.com");
        Alumno alumnoGuardado = new Alumno("Carlos", "4ºESO-A", "carlos@test.com");
        alumnoGuardado.setId(1L);

        // Simular guardado
        when(alumnoService.save(any(Alumno.class))).thenReturn(alumnoGuardado);

        // Paso 1: Crear alumno via POST
        mockMvc.perform(post("/api/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(nuevoAlumno)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.nombre", is("Carlos")))
                .andExpect(jsonPath("$.curso", is("4ºESO-A")))
                .andExpect(jsonPath("$.email", is("carlos@test.com")));

        // Simular busqueda por id
        when(alumnoService.findById(1L)).thenReturn(Optional.of(alumnoGuardado));

        // Paso 2: Verificar que el alumno existe via GET
        mockMvc.perform(get("/api/alumnos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre", is("Carlos")));
    }
}