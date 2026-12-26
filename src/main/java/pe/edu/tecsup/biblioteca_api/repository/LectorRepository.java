package pe.edu.tecsup.biblioteca_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.biblioteca_api.model.Lector;

public interface LectorRepository extends JpaRepository<Lector, Long> {
    boolean existsByEmailIgnoreCase(String email);
}
