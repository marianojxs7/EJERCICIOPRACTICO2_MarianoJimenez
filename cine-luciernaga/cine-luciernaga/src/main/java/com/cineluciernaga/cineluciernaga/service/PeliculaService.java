
package com.cineluciernaga.cineluciernaga.service;

import com.cineluciernaga.cineluciernaga.domain.Pelicula;
import java.util.List;
import java.util.Optional;

public interface PeliculaService {

    List<Pelicula> listarPeliculas();

    List<Pelicula> listarPeliculasActivas();

    Optional<Pelicula> buscarPorId(Long id);

    List<Pelicula> buscarPorTitulo(String titulo);

    List<Pelicula> buscarPorGenero(String genero);

    Pelicula guardarPelicula(Pelicula pelicula);

    void eliminarPelicula(Long id);
}
