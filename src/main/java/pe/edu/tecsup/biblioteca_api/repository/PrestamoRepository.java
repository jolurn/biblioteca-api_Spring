package pe.edu.tecsup.biblioteca_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.biblioteca_api.model.EstadoPrestamo;
import pe.edu.tecsup.biblioteca_api.model.Prestamo;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    long countByLectorIdAndEstado(Long lectorId, EstadoPrestamo estado);

    Page<Prestamo> findByLectorId(Long lectorId, Pageable pageable);

    Page<Prestamo> findByLectorIdAndEstado(Long lectorId, EstadoPrestamo estado, Pageable pageable);
}
