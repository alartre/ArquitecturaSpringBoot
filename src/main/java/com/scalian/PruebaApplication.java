package com.scalian;

import com.scalian.BaseDB.Producto;
import com.scalian.service.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

import java.util.Comparator;
import java.util.List;

@EnableKafka  // 👈 Esto activa los @KafkaListener
@SpringBootApplication
public class
PruebaApplication {
	public static void main(String[] args) {

		List<Producto> productos = List.of(
				new Producto("Teclado", 120, "tecnologia"),
				new Producto("Camiseta", 25, "ropa"),
				new Producto("Raton", 60, "tecnologia"),
				new Producto("Mesa", 150, "muebles")
		);

		// Crear servicios
		ProductosMayorDe50Euros mayor50Service = new ProductosMayorDe50Euros();
		ProductosNombresMayusculas mayusService = new ProductosNombresMayusculas();
		ProductosOrdenados ordenadosService = new ProductosOrdenados();
		ProductosConDescuento descuentoService = new ProductosConDescuento();

		System.out.println("=== GESTOR DE PRODUCTOS ===");

		// 1. Productos > 50€
		System.out.println("Productos con precio > 50 Euros:");
		mayor50Service.filtrarMayor50(productos)
				.forEach(p -> System.out.println("- " + p.getNombre() + ": " + p.getPrecio() + "Euros"));
		System.out.println();

		// 2. Nombres en mayúsculas
		System.out.println("Productos con nombres en mayusculas:");
		mayusService.nombresEnMayusculas(productos)
				.forEach(n -> System.out.println("- " + n));
		System.out.println();

		// 3. Ordenados por precio descendente
		System.out.println("Productos ordenados por precio (descendente):");
		ordenadosService.ordenarPorPrecioDesc(productos)
				.forEach(p -> System.out.println("- " + p.getNombre() + ": " + p.getPrecio() + "Euros"));
		System.out.println();

		// 4. Aplicando descuentos
		System.out.println("Aplicando descuentos...");
		descuentoService.aplicarDescuentos(productos)
				.forEach(System.out::println);

		SpringApplication.run(PruebaApplication.class, args);
	}
}



