
package com.scalian.ArquitecturaSpringBoot;

import com.scalian.ArquitecturaSpringBoot.entity.Libro;
import com.scalian.ArquitecturaSpringBoot.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ArquitecturaSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(ArquitecturaSpringBootApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(LibroRepository libroRepository) {
		return args -> {
			libroRepository.save(new Libro(null, "Clean Code", "Robert C. Martin", 464));
			libroRepository.save(new Libro(null, "El Señor de los Anillos", "J.R.R. Tolkien", 1200));
			libroRepository.save(new Libro(null, "Effective Java", "Joshua Bloch", 416));
		};
	}
}
