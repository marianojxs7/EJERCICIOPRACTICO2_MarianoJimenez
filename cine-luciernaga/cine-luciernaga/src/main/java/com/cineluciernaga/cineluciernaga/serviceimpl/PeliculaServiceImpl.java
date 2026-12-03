
package com.cineluciernaga.cineluciernaga.serviceimpl;

import com.cineluciernaga.cineluciernaga.domain.Pelicula;
import com.cineluciernaga.cineluciernaga.repository.PeliculaRepository;
import com.cineluciernaga.cineluciernaga.service.PeliculaService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaServiceImpl(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pelicula> listarPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pelicula> listarPeliculasActivas() {
        return peliculaRepository.findByActivaTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pelicula> buscarPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pelicula> buscarPorTitulo(String titulo) {
        return peliculaRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pelicula> buscarPorGenero(String genero) {
        return peliculaRepository.findByGeneroIgnoreCase(genero);
    }

    @Override
    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @Override
    public void eliminarPelicula(Long id) {
        peliculaRepository.deleteById(id);
    }
}
