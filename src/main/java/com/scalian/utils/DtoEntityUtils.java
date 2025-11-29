package com.scalian.utils;


import com.scalian.model.dto.LibroDTO;
import com.scalian.model.entity.Libro;

public class DtoEntityUtils {

    public static LibroDTO toDTO(Libro libro) {
        LibroDTO dto = new LibroDTO();
        dto.setId(libro.getId());
        dto.setTitulo(libro.getTitulo());
        dto.setAutor(libro.getAutor());
        dto.setPaginas(libro.getPaginas());
        return dto;
    }

    public static Libro toEntity(LibroDTO dto) {
        Libro libro = new Libro();
        libro.setId(dto.getId());
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setPaginas(dto.getPaginas());
        return libro;
    }
}
