package pe.edu.tecsup.biblioteca_api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.tecsup.biblioteca_api.dto.LibroRequest;
import pe.edu.tecsup.biblioteca_api.dto.LibroResponse;
import pe.edu.tecsup.biblioteca_api.model.Autor;
import pe.edu.tecsup.biblioteca_api.model.Libro;
import pe.edu.tecsup.biblioteca_api.repository.AutorRepository;
import pe.edu.tecsup.biblioteca_api.repository.LibroRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class LibroService {
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    @Transactional
    public LibroResponse crear(LibroRequest request) {
        Autor autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Autor con id " + request.autorId() + " no encontrado"
                ));

        Libro libro = new Libro();
        libro.setTitulo(request.titulo().trim());
        libro.setIsbn(request.isbn().trim());
        libro.setAnioPublicacion(request.anioPublicacion());
        libro.setPrecio(request.precio());
        libro.setAutor(autor);

        Libro guardado = libroRepository.save(libro);
        log.info("Libro creado con id {} para el autor {}", guardado.getId(), autor.getNombre());

        return toResponse(guardado);
    }

    private LibroResponse toResponse(Libro libro) {
        return new LibroResponse(
                libro.getId(),
                libro.getTitulo(),
                libro.getIsbn(),
                libro.getAnioPublicacion(),
                libro.getPrecio(),
                libro.getAutor().getNombre()
        );
    }

    @Transactional(readOnly = true)
    public LibroResponse obtenerPorId(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Libro con id " + id + " no encontrado"
                ));
        return toResponse(libro);
    }

    @Transactional(readOnly = true)
    public Page<LibroResponse> listar(String titulo, Pageable pageable) {
        Page<Libro> pagina = (titulo != null && !titulo.isBlank())
                ? libroRepository.findByTituloContainingIgnoreCase(titulo.trim(), pageable)
                : libroRepository.findAll(pageable);

        return pagina.map(this::toResponse);
    }
}
