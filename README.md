# 📚 biblioteca-api

API REST en capas desarrollada con **Java 21**, **Spring Boot 4.1.x**, **Spring Data JPA**, **Flyway** y **MySQL 8** para la gestión de autores y libros.

## 🚀 Tecnologías utilizadas
- **Java 21** y **Spring Boot 4.1.x**
- **Maven**
- **Spring Web** y **Bean Validation**
- **Spring Data JPA (Hibernate)**
- **Flyway Migration**
- **MySQL 8**
- **Lombok**

## 📂 Estructura del proyecto (Navegable)

Haz clic en cualquier carpeta o archivo para abrirlo directamente en el repositorio:

- **[`src/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src)** — Código fuente y recursos del proyecto
  - **[`src/main/java/pe/edu/tecsup/biblioteca_api/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/java/pe/edu/tecsup/biblioteca_api)**
    - **[`controller/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/java/pe/edu/tecsup/biblioteca_api/controller)** — Controladores REST (`LibroController.java`)
    - **[`service/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/java/pe/edu/tecsup/biblioteca_api/service)** — Lógica de negocio y transacciones (`LibroService.java`)
    - **[`repository/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/java/pe/edu/tecsup/biblioteca_api/repository)** — Repositorios JPA (`AutorRepository.java`, `LibroRepository.java`)
    - **[`dto/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/java/pe/edu/tecsup/biblioteca_api/dto)** — Records de entrada y salida (`LibroRequest.java`, `LibroResponse.java`)
    - **[`model/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/java/pe/edu/tecsup/biblioteca_api/model)** — Entidades JPA (`Autor.java`, `Libro.java`)
  - **[`src/main/resources/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/resources)**
    - **[`db/migration/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/src/main/resources/db/migration)** — Migraciones Flyway (`V1__crear_tablas.sql`)
    - **[`application.yaml`](https://github.com/jolurn/biblioteca-api_Spring/blob/master/src/main/resources/application.yaml)** — Configuración de base de datos, JPA y errores
- **[`.mvn/wrapper/`](https://github.com/jolurn/biblioteca-api_Spring/tree/master/.mvn/wrapper)** — Configuración del Maven Wrapper
- **[`pom.xml`](https://github.com/jolurn/biblioteca-api_Spring/blob/master/pom.xml)** — Dependencias y plugins de Maven
- **[`AGENTS.md`](https://github.com/jolurn/biblioteca-api_Spring/blob/master/AGENTS.md)** — Convenciones, arquitectura y reglas de trabajo con IA
- **[`PROMPTS.md`](https://github.com/jolurn/biblioteca-api_Spring/blob/master/PROMPTS.md)** — Registro de prompts utilizados por requerimiento

## 📌 Endpoints principales

| Método | Ruta | Descripción | Respuestas |
|---|---|---|---|
| `POST` | `/api/libros` | Registrar un nuevo libro con validación | `201 Created`, `400 Bad Request`, `404 Not Found` |
| `GET` | `/api/libros/{id}` | Consultar un libro por su ID | `200 OK`, `404 Not Found` |
| `GET` | `/api/libros` | Listar libros con paginación, ordenamiento (`Pageable`) y filtro opcional `?titulo=` | `200 OK` |

### Ejemplo de petición (`POST /api/libros`)
```json
{
  "titulo": "Travesuras de la niña mala",
  "isbn": "9788420471860",
  "anioPublicacion": 2006,
  "precio": 64.90,
  "autorId": 1
}
```
### Ejemplos de consulta (GET /api/libros)
```json
GET /api/libros?size=3

GET /api/libros?page=1&size=3

GET /api/libros?sort=anioPublicacion,desc&size=1

GET /api/libros?titulo=ciudad
```

⚙️ Cómo ejecutar el proyecto
### Asegurar que MySQL 8 esté en ejecución y exista la base de datos biblioteca.

Verificar las credenciales en application.yaml.

Ejecutar la aplicación desde IntelliJ IDEA (BibliotecaApiApplication) o con Maven:
```json
./mvnw spring-boot:run
```
### Cómo agregarlo en GitHub
1. Haz clic en el botón verde **Add a README** que aparece en tu captura[cite: 8].
2. Pega el contenido anterior.
3. Haz clic en **Commit changes...** en la esquina superior derecha para guardarlo directamente en `master`.

*(Nota: si tu paquete en `src/main/java` se llama `bibliotecaapi` sin guion bajo en lugar de `biblioteca_api`, solo quítale el `_` en esos enlaces para que no dé error 404 al hacer clic.)*
