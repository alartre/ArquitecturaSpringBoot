package com.scalian.ArquitecturaSpringBoot.controller;

import com.scalian.ArquitecturaSpringBoot.dto.LibroDto;
import com.scalian.ArquitecturaSpringBoot.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @PostMapping
    public LibroDto crearLibro(@Valid @RequestBody LibroDto dto) {
        return libroService.crearLibro(dto);
    }

    @GetMapping
    public List<LibroDto> listarTodos() {
        return libroService.listarTodos();
    }

    @GetMapping("/buscar")
    public List<LibroDto> buscarPorAutor(@RequestParam String autor) {
        return libroService.buscarPorAutor(autor);
    }

    @GetMapping("/mayores")
    public List<LibroDto> librosConMasPaginas(@RequestParam int paginas) {
        return libroService.librosConMasPaginasQue(paginas);
    }
}

