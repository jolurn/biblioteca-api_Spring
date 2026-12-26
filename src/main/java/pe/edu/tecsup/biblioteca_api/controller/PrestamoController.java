package pe.edu.tecsup.biblioteca_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.biblioteca_api.dto.PrestamoRequest;
import pe.edu.tecsup.biblioteca_api.dto.PrestamoResponse;
import pe.edu.tecsup.biblioteca_api.model.EstadoPrestamo;
import pe.edu.tecsup.biblioteca_api.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
public class PrestamoController {
    private final PrestamoService prestamoService;

    @PostMapping
    public ResponseEntity<PrestamoResponse> registrar(@Valid @RequestBody PrestamoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prestamoService.registrar(request));
    }

    @PatchMapping("/{id}/devolver")
    public ResponseEntity<PrestamoResponse> devolver(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.devolver(id));
    }

    @GetMapping("/{id}/prestamos")
    public ResponseEntity<Page<PrestamoResponse>> listarPrestamos(
            @PathVariable Long id,
            @RequestParam(required = false) EstadoPrestamo estado,
            @PageableDefault(size = 10, sort = "fechaPrestamo", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(prestamoService.listarPorLector(id, estado, pageable));
    }
}
