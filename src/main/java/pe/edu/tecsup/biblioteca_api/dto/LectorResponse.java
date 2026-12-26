package pe.edu.tecsup.biblioteca_api.dto;

public record LectorResponse(
        Long id,
        String nombre,
        String email
) {
}
