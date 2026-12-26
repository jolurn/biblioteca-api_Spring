package pe.edu.tecsup.biblioteca_api.dto;

import pe.edu.tecsup.biblioteca_api.model.EstadoPrestamo;

import java.time.LocalDate;

public record PrestamoResponse(
        Long id,
        Long libroId,
        String tituloLibro,
        Long lectorId,
        String nombreLector,
        LocalDate fechaPrestamo,
        LocalDate fechaDevolucion,
        EstadoPrestamo estado,
        Integer copiasDisponibles
) {
}
