package pe.edu.tecsup.biblioteca_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.tecsup.biblioteca_api.dto.PrestamoRequest;
import pe.edu.tecsup.biblioteca_api.dto.PrestamoResponse;
import pe.edu.tecsup.biblioteca_api.exception.RecursoNoEncontradoException;
import pe.edu.tecsup.biblioteca_api.exception.ReglaNegocioException;
import pe.edu.tecsup.biblioteca_api.model.EstadoPrestamo;
import pe.edu.tecsup.biblioteca_api.model.Lector;
import pe.edu.tecsup.biblioteca_api.model.Libro;
import pe.edu.tecsup.biblioteca_api.model.Prestamo;
import pe.edu.tecsup.biblioteca_api.repository.LectorRepository;
import pe.edu.tecsup.biblioteca_api.repository.LibroRepository;
import pe.edu.tecsup.biblioteca_api.repository.PrestamoRepository;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PrestamoService {
    private static final int MAX_PRESTAMOS_ACTIVOS = 3;

    private final PrestamoRepository prestamoRepository;
    private final LibroRepository libroRepository;
    private final LectorRepository lectorRepository;

    @Transactional
    public PrestamoResponse registrar(PrestamoRequest request) {
        Libro libro = libroRepository.findById(request.libroId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro " + request.libroId() + " no encontrado"));

        Lector lector = lectorRepository.findById(request.lectorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Lector " + request.lectorId() + " no encontrado"));

        Integer copias = libro.getCopiasDisponibles();
        if (copias == null || copias <= 0) {
            throw new ReglaNegocioException("El libro no tiene copias disponibles");
        }

        long activos = prestamoRepository.countByLectorIdAndEstado(lector.getId(), EstadoPrestamo.ACTIVO);
        if (activos >= MAX_PRESTAMOS_ACTIVOS) {
            throw new ReglaNegocioException("El lector ya tiene 3 préstamos activos");
        }

        libro.setCopiasDisponibles(copias - 1);

        Prestamo prestamo = new Prestamo();
        prestamo.setLibro(libro);
        prestamo.setLector(lector);
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucion(null);
        prestamo.setEstado(EstadoPrestamo.ACTIVO);

        Prestamo guardado = prestamoRepository.save(prestamo);
        return toResponse(guardado);
    }

    private PrestamoResponse toResponse(Prestamo prestamo) {
        Libro libro = prestamo.getLibro();
        Lector lector = prestamo.getLector();
        return new PrestamoResponse(
                prestamo.getId(),
                libro.getId(),
                libro.getTitulo(),
                lector.getId(),
                lector.getNombre(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaDevolucion(),
                prestamo.getEstado(),
                libro.getCopiasDisponibles()
        );
    }
}
