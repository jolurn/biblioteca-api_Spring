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
import pe.edu.tecsup.biblioteca_api.dto.LectorRequest;
import pe.edu.tecsup.biblioteca_api.dto.LectorResponse;
import pe.edu.tecsup.biblioteca_api.dto.PrestamoResponse;
import pe.edu.tecsup.biblioteca_api.model.EstadoPrestamo;
import pe.edu.tecsup.biblioteca_api.service.LectorService;
import pe.edu.tecsup.biblioteca_api.service.PrestamoService;

@RestController
@RequestMapping("/api/lectores")
@RequiredArgsConstructor
public class LectorController {
    private final LectorService lectorService;
    private final PrestamoService prestamoService;

    @PostMapping
    public ResponseEntity<LectorResponse> registrar(@Valid @RequestBody LectorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lectorService.registrar(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LectorResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(lectorService.buscarPorId(id));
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
