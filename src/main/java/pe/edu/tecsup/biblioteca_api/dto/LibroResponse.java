package pe.edu.tecsup.biblioteca_api.dto;

import java.math.BigDecimal;

public record LibroResponse(
        Long id,
        String titulo,
        String isbn,
        Integer anioPublicacion,
        BigDecimal precio,
        String nombreAutor
) {
}
