
package com.cineluciernaga.cineluciernaga.controllers;

import com.cineluciernaga.cineluciernaga.domain.Reserva;
import com.cineluciernaga.cineluciernaga.domain.Usuario;
import com.cineluciernaga.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.cineluciernaga.service.ReservaService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;
    private final UsuarioRepository usuarioRepository;

    public ReservaController(
            ReservaService reservaService,
            UsuarioRepository usuarioRepository) {

        this.reservaService = reservaService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public String misReservas(Principal principal, Model model) {

        Usuario usuario = obtenerUsuario(principal);

        model.addAttribute(
                "reservas",
                reservaService.listarReservasPorUsuario(usuario.getId())
        );

        return "reservas";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelarReserva(
            @PathVariable Long id,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = obtenerUsuario(principal);

        try {
            reservaService.cancelarReserva(id, usuario.getId());

            redirectAttributes.addFlashAttribute(
                    "mensajeExito",
                    "La reserva fue cancelada correctamente."
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/reservas";
    }

    private Usuario obtenerUsuario(Principal principal) {

        return usuarioRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario autenticado."
                ));
    }
}
