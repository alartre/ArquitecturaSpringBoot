package com.scalian.service;

import com.scalian.BaseDB.Producto;
import com.scalian.repository.CalculadoraDescuento;

public class ServicioDescuento {

    public double calcularPrecioConDescuento(Producto producto, CalculadoraDescuento calculadora) {
        return calculadora.aplicarDescuento(producto);
    }
}

