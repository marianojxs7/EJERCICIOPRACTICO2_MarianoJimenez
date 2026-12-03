
package com.cineluciernaga.cineluciernaga.repository;

import com.cineluciernaga.cineluciernaga.domain.Reserva;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByUsuarioId(Long usuarioId);

    List<Reserva> findByUsuarioIdAndEstado(
            Long usuarioId,
            String estado
    );

    @Query("""
           SELECT COALESCE(SUM(r.cantidad), 0)
           FROM Reserva r
           WHERE r.funcion.id = :funcionId
           AND r.estado = 'CONFIRMADA'
           """)
    Long contarEntradasReservadas(@Param("funcionId") Long funcionId);
}
