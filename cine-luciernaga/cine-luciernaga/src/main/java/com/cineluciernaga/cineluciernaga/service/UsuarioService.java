
package com.cineluciernaga.cineluciernaga.service;

import com.cineluciernaga.cineluciernaga.domain.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> listarUsuarios();

    Optional<Usuario> buscarPorId(Long id);

    Optional<Usuario> buscarPorEmail(String email);

    Usuario guardarUsuario(Usuario usuario);

    void eliminarUsuario(Long id);

    boolean existeEmail(String email);
}
