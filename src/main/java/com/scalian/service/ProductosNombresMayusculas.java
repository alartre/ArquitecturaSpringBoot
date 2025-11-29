package com.scalian.service;

import com.scalian.BaseDB.Producto;
import java.util.List;
import java.util.stream.Collectors;

public class ProductosNombresMayusculas{

    public List<String> nombresEnMayusculas(List<Producto> productos) {
        return productos.stream()
                .map(p -> p.getNombre().toUpperCase())
                .collect(Collectors.toList());
    }
}
