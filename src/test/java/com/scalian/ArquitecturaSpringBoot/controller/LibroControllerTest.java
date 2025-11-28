package com.scalian.ArquitecturaSpringBoot.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.scalian.ArquitecturaSpringBoot.model.dto.LibroDTO;
import com.scalian.ArquitecturaSpringBoot.model.entity.Libro;
import com.scalian.ArquitecturaSpringBoot.service.LibroService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LibroController.class)
class LibroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LibroService libroService;

    @Autowired
    private ObjectMapper objectMapper;

    @TestConfiguration
    static class ControllerTestConfig {
        @Bean
        public LibroService libroService() {
            return Mockito.mock(LibroService.class);
        }
    }

    @Test
    void testPostLibros_ConDTOValido_Retorna201Created() throws Exception {
        LibroDTO dtoValido = new LibroDTO("El último trabajo del señor Luna", "César Mallorquí", 248);
        Libro libroGuardado = new Libro(1L, "El último trabajo del señor Luna", "César Mallorquí", 248);

        when(libroService.crearLibro(any(LibroDTO.class))).thenReturn(libroGuardado);

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoValido)))
                .andExpect(status().isCreated()) // Espera un 201
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.titulo").value("El último trabajo del señor Luna"));
    }

    @Test
    void testPostLibros_ConDatosInvalidos_Retorna400BadRequest() throws Exception {
        LibroDTO dtoInvalido = new LibroDTO("", "César Mallorquí", 0);

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoInvalido)))
                .andExpect(status().isBadRequest()); // Espera un 400
    }

    @Test
    void testGetLibrosBuscarPorAutor_Retorna200OK() throws Exception {
        Page<LibroDTO> mockPage = new PageImpl<>(List.of(
                new LibroDTO("Juego de Tornos", "martinez", 6969)
        ));

        when(libroService.buscarPorAutorPaginado(eq("martinez"), any(Pageable.class)))
                .thenReturn(mockPage);

        mockMvc.perform(get("/api/libros/buscar")
                        .param("autor", "martinez"))
                .andExpect(status().isOk()) // Espera un 200
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].titulo").value("Juego de Tornos"));
    }
}