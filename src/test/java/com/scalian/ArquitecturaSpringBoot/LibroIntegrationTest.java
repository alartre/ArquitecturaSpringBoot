package com.scalian.ArquitecturaSpringBoot;

import com.scalian.ArquitecturaSpringBoot.model.dto.LibroDTO;
import com.scalian.ArquitecturaSpringBoot.model.entity.Libro;
import com.scalian.ArquitecturaSpringBoot.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.kafka.consumer.enabled=false")
class LibroIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private LibroRepository libroRepository;

    @BeforeEach
    void setUp() {
        libroRepository.deleteAll();
    }

    @Test
    void testFlujoCompleto_CrearYRecuperarLibro() {
        LibroDTO libroACrear = new LibroDTO("Atherton, La casa del poder", "Patrick Carman", 500);

        ResponseEntity<Libro> postResponse = restTemplate.postForEntity("/api/libros", libroACrear, Libro.class);

        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody());
        Long libroId = postResponse.getBody().getId();
        assertNotNull(libroId);
        assertEquals("Atherton, La casa del poder", postResponse.getBody().getTitulo());

        ParameterizedTypeReference<List<LibroDTO>> responseType = new ParameterizedTypeReference<>() {};

        ResponseEntity<List<LibroDTO>> getResponse = restTemplate.exchange(
                "/api/libros/mayores?paginas=400",
                HttpMethod.GET,
                null,
                responseType
        );

        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertNotNull(getResponse.getBody());
        assertEquals(1, getResponse.getBody().size());
        assertEquals("Atherton, La casa del poder", getResponse.getBody().get(0).getTitulo());
        assertEquals("Patrick Carman", getResponse.getBody().get(0).getAutor());
    }
}