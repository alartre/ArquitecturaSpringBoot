package com.scalian.service;

import com.scalian.BaseDB.Producto;

import java.util.List;
import java.util.stream.Collectors;

public class ProductosConDescuento {

    private final ServicioDescuento servicio = new ServicioDescuento();

    public List<String> aplicarDescuentos(List<Producto> productos) {

        return productos.stream().map(p -> {

            double precioFinal;

            if (p.getPrecio() > 100) {
                precioFinal = servicio.calcularPrecioConDescuento(p, Descuentos.DESCUENTO_10);
            } else if ("tecnología".equalsIgnoreCase(p.getCategoria())) {
                precioFinal = servicio.calcularPrecioConDescuento(p, Descuentos.DESCUENTO_TEC);
            } else {
                precioFinal = p.getPrecio();
            }

            return String.format(
                    "%s (%s): %.2f Euros → %.2f Euros",
                    p.getNombre(),
                    p.getCategoria(),
                    p.getPrecio(),
                    precioFinal
            );
        }).collect(Collectors.toList());
    }
}
