
package com.cineluciernaga.cineluciernaga.service;

import com.cineluciernaga.cineluciernaga.domain.Funcion;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface FuncionService {

    List<Funcion> listarFunciones();

    List<Funcion> listarFuncionesActivas();

    Optional<Funcion> buscarPorId(Long id);

    List<Funcion> buscarPorPelicula(Long peliculaId);

    List<Funcion> buscarPorFechas(
            LocalDateTime inicio,
            LocalDateTime fin
    );

    Funcion guardarFuncion(Funcion funcion);

    void eliminarFuncion(Long id);
}
