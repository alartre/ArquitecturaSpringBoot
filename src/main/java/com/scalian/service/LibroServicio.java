package com.scalian.service;

import com.scalian.model.dto.LibroDTO;
import com.scalian.model.entity.Libro;
import com.scalian.repository.LibroRepositorio;
import com.scalian.utils.DtoEntityUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServicio {

    private final LibroRepositorio repo;

    public LibroServicio(LibroRepositorio repo) {
        this.repo = repo;
    }

    public LibroDTO crearLibro(LibroDTO dto) {
        Libro libro = DtoEntityUtils.toEntity(dto);
        return DtoEntityUtils.toDTO(repo.save(libro));
    }

    public List<LibroDTO> listarLibros() {
        return repo.findAll()
                .stream()
                .map(DtoEntityUtils::toDTO)
                .toList();
    }

    public List<LibroDTO> buscarPorAutor(String autor) {
        return repo.findByAutorContainingIgnoreCase(autor)
                .stream()
                .map(DtoEntityUtils::toDTO)
                .toList();
    }

    public List<LibroDTO> librosMayoresA(int paginas) {
        return repo.librosConMasPaginas(paginas)
                .stream()
                .map(DtoEntityUtils::toDTO)
                .toList();
    }
}
