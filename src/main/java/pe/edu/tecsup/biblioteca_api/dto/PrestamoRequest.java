package pe.edu.tecsup.biblioteca_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PrestamoRequest(
        @NotNull(message = "El libroId es obligatorio")
        @Positive(message = "El libroId debe ser mayor que 0")
        Long libroId,

        @NotNull(message = "El lectorId es obligatorio")
        @Positive(message = "El lectorId debe ser mayor que 0")
        Long lectorId
) {
}
