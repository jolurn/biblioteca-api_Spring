package pe.edu.tecsup.biblioteca_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.biblioteca_api.dto.LibroRequest;
import pe.edu.tecsup.biblioteca_api.dto.LibroResponse;
import pe.edu.tecsup.biblioteca_api.service.LibroService;

@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService libroService;

    @PostMapping
    public ResponseEntity<LibroResponse> crear(@Valid @RequestBody LibroRequest request) {
        LibroResponse creado = libroService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<Page<LibroResponse>> listar(
            @RequestParam(required = false) String titulo,
            Pageable pageable
    ) {
        return ResponseEntity.ok(libroService.listar(titulo, pageable));
    }


}
