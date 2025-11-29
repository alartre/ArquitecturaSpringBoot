package com.scalian.repository;

import com.scalian.BaseDB.Producto;

@FunctionalInterface
public interface CalculadoraDescuento {
    double aplicarDescuento(Producto producto);
}
