# ArquitecturaSpringBoot

## Ejercicio de Testing:

Ejercicio propuesto — Testing en Spring Boot
Objetivo:
Utilizando la API de Libros desarrollada en el ejercicio anterior, implementar una estrategia de pruebas completa aplicando las herramientas y buenas prácticas vistas en clase.

Requerimientos del ejercicio
1) Pruebas Unitarias (Service Layer)
Usar JUnit 5 + Mockito

Aplicar patrón AAA (Arrange – Act – Assert)

Mockear el Repository (@Mock, @InjectMocks)

Validar:

Crear libro exitosamente

Error al crear libro inválido (título vacío o páginas < 1)

Búsqueda por autor delega correctamente al repositorio

Verificar interacción con el repositorio: verify(repository).save(...)

2) Pruebas Web (Controller)
Usar @WebMvcTest + MockMvc

Tests requeridos:

POST /api/libros con DTO válido → 201 Created

POST /api/libros con datos inválidos → 400 Bad Request

GET /api/libros/buscar?autor=martin → 200 OK


3) Pruebas de Integración (Testcontainers)
Levantar PostgreSQL con Testcontainers

Validar flujo completo:

Crear libro vía repository/service/API

Recuperarlo y verificar datos

Integrar propiedades mediante @DynamicPropertySource

Asegurarse que los tests corran sin depender de entorno local (docker necesario).

4) Extras (Opcional)
Test de serialización con @JsonTest

Reporte JaCoCo con cobertura mínima sugerida: 80%
Pistas
Usar convenciones de nombres claras

Tests rápidos, aislados y legibles

No abusar de mocks (solo service)

Utilizar assertThrows, ArgumentCaptor, @CsvSource donde aplique