
package com.cineluciernaga.cineluciernaga.repository;

import com.cineluciernaga.cineluciernaga.domain.Funcion;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionRepository extends JpaRepository<Funcion, Long> {

    List<Funcion> findByActivaTrueAndPeliculaActivaTrueAndFechaHoraAfter(
            LocalDateTime fechaActual
    );

    List<Funcion> findByPeliculaId(Long peliculaId);

    List<Funcion> findByFechaHoraBetween(
            LocalDateTime inicio,
            LocalDateTime fin
    );
}
