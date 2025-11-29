package com.scalian.service;

import com.scalian.BaseDB.Producto;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProductosOrdenados {

    public List<Producto> ordenarPorPrecioDesc(List<Producto> productos) {
        return productos.stream()
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());
    }
}
