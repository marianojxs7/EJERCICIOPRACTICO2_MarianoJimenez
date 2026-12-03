
package com.cineluciernaga.cineluciernaga.serviceimpl;

import com.cineluciernaga.cineluciernaga.domain.Funcion;
import com.cineluciernaga.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.cineluciernaga.service.FuncionService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FuncionServiceImpl implements FuncionService {

    private final FuncionRepository funcionRepository;

    public FuncionServiceImpl(FuncionRepository funcionRepository) {
        this.funcionRepository = funcionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> listarFunciones() {
        return funcionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> listarFuncionesActivas() {
        return funcionRepository
                .findByActivaTrueAndPeliculaActivaTrueAndFechaHoraAfter(
                        LocalDateTime.now()
                );
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Funcion> buscarPorId(Long id) {
        return funcionRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> buscarPorPelicula(Long peliculaId) {
        return funcionRepository.findByPeliculaId(peliculaId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Funcion> buscarPorFechas(
            LocalDateTime inicio,
            LocalDateTime fin
    ) {
        return funcionRepository.findByFechaHoraBetween(inicio, fin);
    }

    @Override
    public Funcion guardarFuncion(Funcion funcion) {
        return funcionRepository.save(funcion);
    }

    @Override
    public void eliminarFuncion(Long id) {
        funcionRepository.deleteById(id);
    }
}
