
package com.cineluciernaga.cineluciernaga.service;

import com.cineluciernaga.cineluciernaga.domain.Reserva;
import java.util.List;
import java.util.Optional;

public interface ReservaService {

    List<Reserva> listarReservas();

    List<Reserva> listarReservasPorUsuario(Long usuarioId);

    Optional<Reserva> buscarPorId(Long id);

    Reserva realizarReserva(
            Long usuarioId,
            Long funcionId,
            Short cantidad
    );

    void cancelarReserva(Long reservaId, Long usuarioId);

    Long contarEntradasReservadas(Long funcionId);
}
