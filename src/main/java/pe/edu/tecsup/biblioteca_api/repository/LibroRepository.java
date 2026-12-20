package pe.edu.tecsup.biblioteca_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.biblioteca_api.model.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    Page<Libro> findByTituloContainingIgnoreCase(String titulo, Pageable pageable);
}
