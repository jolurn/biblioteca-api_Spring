package pe.edu.tecsup.biblioteca_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.biblioteca_api.dto.LectorRequest;
import pe.edu.tecsup.biblioteca_api.dto.LectorResponse;
import pe.edu.tecsup.biblioteca_api.service.LectorService;

@RestController
@RequestMapping("/api/lectores")
@RequiredArgsConstructor
public class LectorController {
    private final LectorService lectorService;

    @PostMapping
    public ResponseEntity<LectorResponse> registrar(@Valid @RequestBody LectorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lectorService.registrar(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LectorResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(lectorService.buscarPorId(id));
    }
}
