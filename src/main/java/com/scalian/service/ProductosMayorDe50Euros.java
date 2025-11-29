package com.scalian.service;

import com.scalian.BaseDB.Producto;

import java.util.List;
import java.util.stream.Collectors;

public class ProductosMayorDe50Euros {

    public List<Producto> filtrarMayor50(List<Producto> productos) {
        return productos.stream()
                .filter(p -> p.getPrecio() > 50)
                .collect(Collectors.toList());
    }
}
