package com.scalian.ArquitecturaSpringBoot.service;

import com.scalian.ArquitecturaSpringBoot.dto.LibroDto;
import com.scalian.ArquitecturaSpringBoot.entity.Libro;
import com.scalian.ArquitecturaSpringBoot.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    // Crear libro
    public LibroDto crearLibro(LibroDto dto) {
        Libro libro = mapToEntity(dto);
        Libro guardado = libroRepository.save(libro);
        return mapToDto(guardado);
    }

    // Listar todos
    public List<LibroDto> listarTodos() {
        return libroRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // Buscar por autor
    public List<LibroDto> buscarPorAutor(String autor) {
        return libroRepository.findByAutorContainingIgnoreCase(autor)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // Libros con más páginas que X
    public List<LibroDto> librosConMasPaginasQue(int paginas) {
        return libroRepository.buscarLibrosConMasPaginasQue(paginas)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    // Métodos de mapeo
    private LibroDto mapToDto(Libro libro) {
        return new LibroDto(libro.getId(), libro.getTitulo(), libro.getAutor(), libro.getPaginas());
    }

    private Libro mapToEntity(LibroDto dto) {
        return new Libro(dto.getId(), dto.getTitulo(), dto.getAutor(), dto.getPaginas());
    }
}
