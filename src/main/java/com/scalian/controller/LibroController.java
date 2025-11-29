package com.scalian.controller;

import com.scalian.model.dto.LibroDTO;
import com.scalian.service.LibroServicio;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroServicio service;

    public LibroController(LibroServicio service) {
        this.service = service;
    }

    @PostMapping
    public LibroDTO crear(@Valid @RequestBody LibroDTO dto) {
        return service.crearLibro(dto);
    }

    @GetMapping
    public List<LibroDTO> listar() {
        return service.listarLibros();
    }

    @GetMapping("/buscar")
    public List<LibroDTO> buscarPorAutor(@RequestParam String autor) {
        return service.buscarPorAutor(autor);
    }

    @GetMapping("/mayores")
    public List<LibroDTO> mayores(@RequestParam int paginas) {
        return service.librosMayoresA(paginas);
    }
}