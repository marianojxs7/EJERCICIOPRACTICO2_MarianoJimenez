
package com.cineluciernaga.cineluciernaga.serviceimpl;

import com.cineluciernaga.cineluciernaga.domain.Funcion;
import com.cineluciernaga.cineluciernaga.domain.Reserva;
import com.cineluciernaga.cineluciernaga.domain.Usuario;
import com.cineluciernaga.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.cineluciernaga.repository.ReservaRepository;
import com.cineluciernaga.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.cineluciernaga.service.ReservaService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;
    private final FuncionRepository funcionRepository;

    public ReservaServiceImpl(
            ReservaRepository reservaRepository,
            UsuarioRepository usuarioRepository,
            FuncionRepository funcionRepository) {

        this.reservaRepository = reservaRepository;
        this.usuarioRepository = usuarioRepository;
        this.funcionRepository = funcionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reserva> listarReservasPorUsuario(Long usuarioId) {
        return reservaRepository.findByUsuarioId(usuarioId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }

    @Override
    public Reserva realizarReserva(
            Long usuarioId,
            Long funcionId,
            Short cantidad) {

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de entradas debe ser mayor que cero."
            );
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El usuario no existe."
                ));

        if (!Boolean.TRUE.equals(usuario.getActivo())) {
            throw new IllegalArgumentException(
                    "El usuario se encuentra inactivo."
            );
        }

        Funcion funcion = funcionRepository.findById(funcionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La función no existe."
                ));

        if (!Boolean.TRUE.equals(funcion.getActiva())
                || !Boolean.TRUE.equals(funcion.getPelicula().getActiva())) {
            throw new IllegalArgumentException(
                    "La función o la película no están activas."
            );
        }

        if (!funcion.getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "No se pueden reservar entradas para una función que ya inició."
            );
        }

        Long reservadas = contarEntradasReservadas(funcionId);

        long disponibles = funcion.getCapacidad().longValue() - reservadas;

        if (cantidad.longValue() > disponibles) {
            throw new IllegalArgumentException(
                    "No hay suficientes entradas disponibles."
            );
        }

        Reserva reserva = new Reserva();
        reserva.setUsuario(usuario);
        reserva.setFuncion(funcion);
        reserva.setCantidad(cantidad);
        reserva.setEstado("CONFIRMADA");

        return reservaRepository.save(reserva);
    }

    @Override
    public void cancelarReserva(Long reservaId, Long usuarioId) {

        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La reserva no existe."
                ));

        if (!reserva.getUsuario().getId().equals(usuarioId)) {
            throw new IllegalArgumentException(
                    "No puedes cancelar una reserva que pertenece a otro usuario."
            );
        }

        if (!"CONFIRMADA".equals(reserva.getEstado())) {
            throw new IllegalArgumentException(
                    "La reserva ya se encuentra cancelada."
            );
        }

        if (!reserva.getFuncion().getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "No se puede cancelar una reserva después de iniciar la función."
            );
        }

        reserva.setEstado("CANCELADA");
        reservaRepository.save(reserva);
    }

    @Override
    @Transactional(readOnly = true)
    public Long contarEntradasReservadas(Long funcionId) {
        Long cantidad = reservaRepository.contarEntradasReservadas(funcionId);
        return cantidad != null ? cantidad : 0L;
    }
}
