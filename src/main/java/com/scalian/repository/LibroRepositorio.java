package com.scalian.repository;

import com.scalian.model.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibroRepositorio extends JpaRepository<Libro, Long> {


    List<Libro> findByAutorContainingIgnoreCase(String autor);


    @Query("SELECT l FROM Libro l WHERE l.paginas > :paginas")
    List<Libro> librosConMasPaginas(int paginas);
}
