package com.scalian.service;

import com.scalian.repository.CalculadoraDescuento;

public class Descuentos {

    public static final CalculadoraDescuento DESCUENTO_10 =
            p -> p.getPrecio() > 100 ? p.getPrecio() * 0.90 : p.getPrecio();

    public static final CalculadoraDescuento DESCUENTO_TEC =
            p -> "tecnología".equalsIgnoreCase(p.getCategoria()) ?
                    p.getPrecio() * 0.95 : p.getPrecio();
}
