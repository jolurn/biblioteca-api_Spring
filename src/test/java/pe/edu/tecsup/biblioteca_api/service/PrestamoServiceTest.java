package pe.edu.tecsup.biblioteca_api.service;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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

@ExtendWith(MockitoExtension.class)
public class PrestamoServiceTest {
    @Mock
    private PrestamoRepository prestamoRepository;

    @Mock
    private LibroRepository libroRepository;

    @Mock
    private LectorRepository lectorRepository;

    @InjectMocks
    private PrestamoService prestamoService;

    @Test
    void registrar_creaPrestamoYDescuentaCopia() {
        Libro libro = new Libro();
        libro.setId(1L);
        libro.setTitulo("Cien años de soledad");
        libro.setCopiasDisponibles(2);

        Lector lector = new Lector();
        lector.setId(1L);
        lector.setNombre("Carla Mendoza");

        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(lectorRepository.findById(1L)).thenReturn(Optional.of(lector));
        when(prestamoRepository.countByLectorIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(1L);
        when(prestamoRepository.save(any(Prestamo.class))).thenAnswer(inv -> {
            Prestamo p = inv.getArgument(0);
            p.setId(10L);
            return p;
        });

        PrestamoResponse response = prestamoService.registrar(new PrestamoRequest(1L, 1L));

        assertThat(response.id()).isEqualTo(10L);
        assertThat(response.estado()).isEqualTo(EstadoPrestamo.ACTIVO);
        assertThat(response.fechaPrestamo()).isEqualTo(LocalDate.now());
        assertThat(response.copiasDisponibles()).isEqualTo(1);
        assertThat(libro.getCopiasDisponibles()).isEqualTo(1);
        verify(prestamoRepository).save(any(Prestamo.class));
    }

    @Test
    void registrar_lanza404SiLibroNoExiste() {
        when(libroRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> prestamoService.registrar(new PrestamoRequest(99L, 1L)))
                .isInstanceOf(RecursoNoEncontradoException.class);

        verify(prestamoRepository, never()).save(any());
    }

    @Test
    void registrar_lanza404SiLectorNoExiste() {
        Libro libro = new Libro();
        libro.setId(1L);
        libro.setCopiasDisponibles(2);

        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(lectorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> prestamoService.registrar(new PrestamoRequest(1L, 99L)))
                .isInstanceOf(RecursoNoEncontradoException.class);

        verify(prestamoRepository, never()).save(any());
    }

    @Test
    void registrar_lanza409SiNoHayCopias() {
        Libro libro = new Libro();
        libro.setId(8L);
        libro.setCopiasDisponibles(0);

        Lector lector = new Lector();
        lector.setId(1L);

        when(libroRepository.findById(8L)).thenReturn(Optional.of(libro));
        when(lectorRepository.findById(1L)).thenReturn(Optional.of(lector));

        assertThatThrownBy(() -> prestamoService.registrar(new PrestamoRequest(8L, 1L)))
                .isInstanceOf(ReglaNegocioException.class);

        assertThat(libro.getCopiasDisponibles()).isZero();
        verify(prestamoRepository, never()).save(any());
    }

    @Test
    void registrar_lanza409SiLectorTieneTresActivos() {
        Libro libro = new Libro();
        libro.setId(1L);
        libro.setCopiasDisponibles(2);

        Lector lector = new Lector();
        lector.setId(1L);

        when(libroRepository.findById(1L)).thenReturn(Optional.of(libro));
        when(lectorRepository.findById(1L)).thenReturn(Optional.of(lector));
        when(prestamoRepository.countByLectorIdAndEstado(1L, EstadoPrestamo.ACTIVO)).thenReturn(3L);

        assertThatThrownBy(() -> prestamoService.registrar(new PrestamoRequest(1L, 1L)))
                .isInstanceOf(ReglaNegocioException.class);

        assertThat(libro.getCopiasDisponibles()).isEqualTo(2);
        verify(prestamoRepository, never()).save(any());
    }

    @Test
    void devolver_marcaDevueltoAsignaFechaYSumaCopia() {
        Libro libro = new Libro();
        libro.setId(1L);
        libro.setTitulo("Cien años de soledad");
        libro.setCopiasDisponibles(1);

        Lector lector = new Lector();
        lector.setId(1L);
        lector.setNombre("Carla Mendoza");

        Prestamo prestamo = new Prestamo();
        prestamo.setId(10L);
        prestamo.setLibro(libro);
        prestamo.setLector(lector);
        prestamo.setFechaPrestamo(LocalDate.now().minusDays(3));
        prestamo.setEstado(EstadoPrestamo.ACTIVO);

        when(prestamoRepository.findById(10L)).thenReturn(Optional.of(prestamo));
        when(prestamoRepository.save(any(Prestamo.class))).thenAnswer(inv -> inv.getArgument(0));

        PrestamoResponse response = prestamoService.devolver(10L);

        assertThat(response.estado()).isEqualTo(EstadoPrestamo.DEVUELTO);
        assertThat(response.fechaDevolucion()).isEqualTo(LocalDate.now());
        assertThat(response.copiasDisponibles()).isEqualTo(2);
        assertThat(libro.getCopiasDisponibles()).isEqualTo(2);
    }

    @Test
    void devolver_lanza404SiPrestamoNoExiste() {
        when(prestamoRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> prestamoService.devolver(999L))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    @Test
    void devolver_lanza409SiYaFueDevuelto() {
        Libro libro = new Libro();
        libro.setId(1L);
        libro.setCopiasDisponibles(2);

        Lector lector = new Lector();
        lector.setId(1L);

        Prestamo prestamo = new Prestamo();
        prestamo.setId(10L);
        prestamo.setLibro(libro);
        prestamo.setLector(lector);
        prestamo.setEstado(EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now().minusDays(1));

        when(prestamoRepository.findById(10L)).thenReturn(Optional.of(prestamo));

        assertThatThrownBy(() -> prestamoService.devolver(10L))
                .isInstanceOf(ReglaNegocioException.class);

        assertThat(libro.getCopiasDisponibles()).isEqualTo(2);
        verify(prestamoRepository, never()).save(any());
    }

    @Test
    void listarPorLector_lanza404SiLectorNoExiste() {
        when(lectorRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> prestamoService.listarPorLector(999L, null, Pageable.unpaged()))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }
}
