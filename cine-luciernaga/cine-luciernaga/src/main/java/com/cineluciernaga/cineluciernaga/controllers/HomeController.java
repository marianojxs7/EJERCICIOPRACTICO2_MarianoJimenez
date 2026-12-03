
package com.cineluciernaga.cineluciernaga.controllers;

import com.cineluciernaga.cineluciernaga.domain.Usuario;
import com.cineluciernaga.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.cineluciernaga.service.FuncionService;
import com.cineluciernaga.cineluciernaga.service.ReservaService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
public class HomeController {

    private final FuncionService funcionService;
    private final ReservaService reservaService;
    private final UsuarioRepository usuarioRepository;

    public HomeController(
            FuncionService funcionService,
            ReservaService reservaService,
            UsuarioRepository usuarioRepository) {

        this.funcionService = funcionService;
        this.reservaService = reservaService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping({"/", "/inicio"})
    public String inicio() {
        return "index";
    }

    @GetMapping("/cartelera")
    public String cartelera(Model model) {
        model.addAttribute(
                "funciones",
                funcionService.listarFuncionesActivas()
        );

        return "cartelera";
    }

    @PostMapping("/reservar")
    public String reservar(
            @RequestParam Long funcionId,
            @RequestParam Short cantidad,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {
            Usuario usuario = usuarioRepository.findByEmail(
                    principal.getName()
            ).orElseThrow(() -> new IllegalArgumentException(
                    "No se encontró el usuario."
            ));

            reservaService.realizarReserva(
                    usuario.getId(),
                    funcionId,
                    cantidad
            );

            redirectAttributes.addFlashAttribute(
                    "mensajeExito",
                    "Tu reserva se realizó correctamente."
            );

            return "redirect:/reservas";

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/cartelera";
        }
    }

    @GetMapping("/contacto")
    public String contacto() {
        return "contacto";
    }

    @PostMapping("/contacto")
    public String enviarContacto(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String mensaje,
            RedirectAttributes redirectAttributes) {

        if (nombre == null || nombre.isBlank()
                || email == null || email.isBlank()
                || mensaje == null || mensaje.isBlank()) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Todos los campos son obligatorios."
            );

            return "redirect:/contacto";
        }

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "Gracias por contactarnos. Hemos recibido tu mensaje."
        );

        return "redirect:/contacto";
    }
}
