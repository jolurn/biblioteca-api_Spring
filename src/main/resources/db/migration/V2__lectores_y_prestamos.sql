ALTER TABLE libros
    ADD COLUMN copias_disponibles INT NOT NULL DEFAULT 2;

CREATE TABLE lectores (
    id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email  VARCHAR(120) NOT NULL UNIQUE
);

CREATE TABLE prestamos (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    libro_id         BIGINT      NOT NULL,
    lector_id        BIGINT      NOT NULL,
    fecha_prestamo   DATE        NOT NULL,
    fecha_devolucion DATE        NULL,
    estado           VARCHAR(10) NOT NULL,
    FOREIGN KEY (libro_id) REFERENCES libros (id),
    FOREIGN KEY (lector_id) REFERENCES lectores (id)
);

INSERT INTO lectores (nombre, email) VALUES
    ('Carla Mendoza', 'carla.mendoza@example.com'),
    ('Diego Paredes', 'diego.paredes@example.com');

UPDATE libros
SET copias_disponibles = 0
WHERE id = 8;

