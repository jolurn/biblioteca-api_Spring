# Registro de Prompts — biblioteca-api

| # | Requerimiento | Prompt usado | Archivos creados / modificados | Resultado y ajustes |
|---|---|---|---|---|
| 1 | Req 1: Entidades y repositorios | "Redacta el código de las entidades Autor y Libro y sus repositorios JPA." | `Autor.java`, `Libro.java`, `AutorRepository.java`, `LibroRepository.java`, `AGENTS.md` | Entidades con `@Getter`, `@Setter`, `@NoArgsConstructor` (sin `@Data`) y relación `@ManyToOne(fetch = FetchType.LAZY)`. Se validó el arranque con Flyway y Hibernate. |
| 2 | Req 2: Registrar un libro (`POST /api/libros`) | "Dame el paso a paso para implementar el Requerimiento 2 (`POST /api/libros`) con DTOs, validaciones y códigos 201/400/404." | `LibroRequest.java`, `LibroResponse.java`, `LibroService.java`, `LibroController.java`, `application.yaml`, `PROMPTS.md` | Se corrigió la clave `spring:` duplicada en `application.yaml`, se agregaron validaciones con Bean Validation y manejo de `404` cuando no existe el autor. |

