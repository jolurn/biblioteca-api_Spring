package pe.edu.tecsup.biblioteca_api.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record LibroRequest(
        @NotBlank(message = "El título es obligatorio")
        @Size(min = 2, max = 120, message = "El título debe tener entre 2 y 120 caracteres")
        String titulo,

        @NotBlank(message = "El ISBN es obligatorio")
        @Size(min = 10, max = 13, message = "El ISBN debe tener entre 10 y 13 caracteres")
        String isbn,

        @NotNull(message = "El año de publicación es obligatorio")
        @Min(value = 1450, message = "El año de publicación debe ser mayor o igual a 1450")
        @Max(value = 2026, message = "El año de publicación debe ser menor o igual a 2026")
        Integer anioPublicacion,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor que 0")
        BigDecimal precio,

        @NotNull(message = "El autorId es obligatorio")
        Long autorId
) {

}
