# AGENTS.md — biblioteca-api

## Contexto del proyecto
- API REST en Java 21 y Spring Boot 4.1.x con Maven, Spring Data JPA, Flyway y MySQL.
- Dominio: biblioteca con `Autor` (1:N con `Libro`) y `Libro` (N:1 hacia `Autor`).
- Base de datos gestionada con migraciones Flyway (`src/main/resources/db/migration`) y `ddl-auto: validate`.

## Arquitectura y convenciones
- Respetar estrictamente la arquitectura en capas: `controller` -> `service` -> `repository`.
- El controlador no accede directamente al repositorio ni contiene lógica de negocio.
- Usar `record` para DTOs de entrada y salida; nunca exponer entidades JPA en los endpoints.
- En entidades JPA: usar `@Getter`, `@Setter` y `@NoArgsConstructor` de Lombok; **nunca** usar `@Data`.
- Relaciones JPA en `FetchType.LAZY` y con `@JoinColumn` en el lado dueño.
- Paginación y ordenamiento con `Pageable` y DTOs en las respuestas de listas.

## Flujo de trabajo con IA
- En cada conversación nueva, pedir primero que lea este archivo `AGENTS.md`.
- Pedir siempre el plan antes de modificar código y revisar el `diff` antes de aceptar cambios.
- No integrar código que no se entienda ni pueda explicarse línea por línea.
- Registrar cada prompt (incluidos los que requieran ajustes) y hacer un commit por requerimiento.