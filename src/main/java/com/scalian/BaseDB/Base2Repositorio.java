package com.scalian.BaseDB;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface Base2Repositorio extends JpaRepository<Base2, Long> {
    List<Base2> findByNombre(String nombre);
}

