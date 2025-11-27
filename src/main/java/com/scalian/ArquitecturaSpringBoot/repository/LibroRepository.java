package com.scalian.ArquitecturaSpringBoot.repository;

import com.scalian.ArquitecturaSpringBoot.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByAutorContainingIgnoreCase(String autor);

    @Query("SELECT l FROM Libro l WHERE l.paginas > :paginas")
    List<Libro> buscarLibrosConMasPaginasQue(int paginas);
}
