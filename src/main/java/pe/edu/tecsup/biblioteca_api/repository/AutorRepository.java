package pe.edu.tecsup.biblioteca_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.biblioteca_api.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
