package pe.edu.tecsup.biblioteca_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.tecsup.biblioteca_api.dto.LectorRequest;
import pe.edu.tecsup.biblioteca_api.dto.LectorResponse;
import pe.edu.tecsup.biblioteca_api.exception.RecursoNoEncontradoException;
import pe.edu.tecsup.biblioteca_api.exception.ReglaNegocioException;
import pe.edu.tecsup.biblioteca_api.model.Lector;
import pe.edu.tecsup.biblioteca_api.repository.LectorRepository;

@Service
@RequiredArgsConstructor
public class LectorService {
    private final LectorRepository lectorRepository;

    @Transactional
    public LectorResponse registrar(LectorRequest request) {
        String emailNormalizado = request.email().trim().toLowerCase();

        if (lectorRepository.existsByEmailIgnoreCase(emailNormalizado)) {
            throw new ReglaNegocioException("Ya existe un lector con el email: " + emailNormalizado);
        }

        Lector lector = new Lector();
        lector.setNombre(request.nombre().trim());
        lector.setEmail(emailNormalizado);

        Lector guardado = lectorRepository.save(lector);
        return toResponse(guardado);
    }

    @Transactional(readOnly = true)
    public LectorResponse buscarPorId(Long id) {
        Lector lector = lectorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Lector " + id + " no encontrado"));
        return toResponse(lector);
    }

    private LectorResponse toResponse(Lector lector) {
        return new LectorResponse(lector.getId(), lector.getNombre(), lector.getEmail());
    }
}
