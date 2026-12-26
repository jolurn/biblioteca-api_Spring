# AGENTS.md — biblioteca-api (Proyecto Integrador)

## 1. Descripción y stack
API REST en capas para la gestión de una biblioteca digital (autores, libros, lectores y préstamos). No incluye autenticación ni autorización.
- Java 21, Spring Boot 4.1.x, Maven
- Spring Web, Bean Validation, Spring Data JPA (Hibernate)
- MySQL 8, Flyway Migration
- Lombok, MapStruct (opcional si el mapeo se hace en el servicio)
- springdoc-openapi (Swagger UI)
- JUnit 5, AssertJ, Mockito, MockMvc y JaCoCo 0.8.x

## 2. Arquitectura y convenciones
- Paquete base: `pe.edu.tecsup.biblioteca_api`
- Capas obligatorias: `controller` → `service` → `repository`.
  - El `controller` no accede al `repository` ni expone entidades JPA.
- DTOs como `record` de Java (`*Request`, `*Response`) con Bean Validation (`@Valid`).
- Entidades JPA (`model`): usar `@Getter`, `@Setter`, `@NoArgsConstructor` (prohibido `@Data`).
- Relaciones entre entidades: siempre `@ManyToOne(fetch = FetchType.LAZY)` con `@JoinColumn`.
- Configuración JPA: `ddl-auto: validate` y `open-in-view: false`.
  - En los métodos de lectura del servicio que accedan a relaciones `LAZY`, usar `@Transactional(readOnly = true)`.
- Base de datos: nunca modificar migraciones Flyway ya ejecutadas (`V1__crear_tablas.sql`). Los cambios nuevos van en `V2__lectores_y_prestamos.sql`.

## 3. Manejo de errores, perfiles y documentación
- Excepciones propias: `RecursoNoEncontradoException` (404) y `ReglaNegocioException` (409).
- `GlobalExceptionHandler` con `@RestControllerAdvice` respondiendo en formato `ProblemDetail`.
- Perfiles de Spring: `dev`, `prod` y `test` (`application-test.yaml`).
- Documentación OpenAPI con `springdoc` y Swagger UI.

## 4. Pruebas (Spring Boot 4)
- Usar `@MockitoBean` (no `@MockBean`) y `@WebMvcTest` del paquete `org.springframework.boot.webmvc.test.autoconfigure`.
- Servicios: pruebas unitarias con JUnit 5 y Mockito (`@ExtendWith(MockitoExtension.class)`), sin levantar Spring.
- Controladores: `@WebMvcTest` con `MockMvc` y el servicio simulado.
- Integración: `@SpringBootTest`, `@AutoConfigureMockMvc`, `@ActiveProfiles("test")` y `@Transactional`.
- Aserciones con AssertJ y valores esperados escritos a mano (sin repetir la fórmula del servicio).
- Nombre de cada prueba: `metodo_resultadoEsperado`.
- Estructura: preparar, ejecutar, verificar.
- Al escribir pruebas **no se modifica el código de `src/main`**. Si una prueba revela un error de la aplicación, se informa y se espera.
- Cobertura mínima: 70% de líneas en el paquete `service` con JaCoCo.
- Ejecución: `./mvnw test` (en Windows: `.\mvnw.cmd test`).

## 5. Reglas de trabajo
- Antes de escribir código de un hito, listar los casos de prueba (especialmente en el Hito 3 para préstamos).
- Revisar el diff completo antes de aceptar cada cambio.
- Registrar cada prompt en `PROMPTS.md` y hacer un commit por hito.
