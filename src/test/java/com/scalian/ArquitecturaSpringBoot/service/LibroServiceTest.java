package com.scalian.ArquitecturaSpringBoot.service;

import com.scalian.ArquitecturaSpringBoot.model.dto.LibroDTO;
import com.scalian.ArquitecturaSpringBoot.model.entity.Libro;
import com.scalian.ArquitecturaSpringBoot.repository.LibroRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import com.scalian.ArquitecturaSpringBoot.kafka.LibroEventProducer;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibroServiceTest {

    @Mock
    private LibroRepository libroRepository;

    @Mock
    private LibroEventProducer producer;

    @InjectMocks
    private LibroService libroService;

    @Test
    void testCrearLibroExitosamente() {
        LibroDTO dto = new LibroDTO("El Señor del Carajillo", "Trolkien", 666);
        Libro libroGuardado = new Libro(1L, "El Señor del Carajillo", "Trolkien", 666);

        when(libroRepository.save(any(Libro.class))).thenReturn(libroGuardado);

        ArgumentCaptor<Libro> libroCaptor = ArgumentCaptor.forClass(Libro.class);

        Libro resultado = libroService.crearLibro(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("El Señor del Carajillo", resultado.getTitulo());

        verify(libroRepository, times(1)).save(libroCaptor.capture());

        verify(producer, times(1)).sendLibroEvent(
                eq(libroGuardado),
                eq("CREATED")
        );

        assertNull(libroCaptor.getValue().getId());
        assertEquals("Trolkien", libroCaptor.getValue().getAutor());
    }

    @Test
    void testErrorAlCrearLibroInvalido_TituloVacio() {
        LibroDTO dtoTituloVacio = new LibroDTO("", "Autor Válido", 100);

        assertThrows(IllegalArgumentException.class, () -> {
            libroService.crearLibro(dtoTituloVacio);
        }, "El título no puede estar vacío");

        verify(libroRepository, never()).save(any(Libro.class));
    }

    @Test
    void testErrorAlCrearLibroInvalido_PaginasMenoresAUno() {
        LibroDTO dtoPaginasCero = new LibroDTO("Título Válido", "Autor Válido", 0);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            libroService.crearLibro(dtoPaginasCero);
        });

        assertEquals("El libro debe tener al menos 1 página", exception.getMessage());

        verify(libroRepository, never()).save(any(Libro.class));
    }

    @Test
    void testBusquedaPorAutorDelegaCorrectamente() {
        String autor = "martinez";
        Pageable pageable = Pageable.unpaged();
        Page<Libro> mockPage = new PageImpl<>(List.of(
                new Libro(1L, "Juego de Tornos", "martinez", 6969)
        ));

        when(libroRepository.buscarPorAutor(autor, pageable)).thenReturn(mockPage);

        Page<LibroDTO> resultado = libroService.buscarPorAutorPaginado(autor, pageable);

        assertNotNull(resultado);
        assertEquals(1, resultado.getTotalElements());
        assertEquals("Juego de Tornos", resultado.getContent().get(0).getTitulo());

        verify(libroRepository).buscarPorAutor(autor, pageable);
    }
}