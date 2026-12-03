
package com.cineluciernaga.cineluciernaga.controllers;

import com.cineluciernaga.cineluciernaga.domain.Rol;
import com.cineluciernaga.cineluciernaga.domain.Usuario;
import com.cineluciernaga.cineluciernaga.repository.RolRepository;
import com.cineluciernaga.cineluciernaga.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
public class LoginController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginController(
            UsuarioService usuarioService,
            RolRepository rolRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioService = usuarioService;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String password,
            RedirectAttributes redirectAttributes) {

        if (nombre == null || nombre.isBlank()
                || email == null || email.isBlank()
                || password == null || password.isBlank()) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Todos los campos son obligatorios."
            );

            return "redirect:/registro";
        }

        if (usuarioService.existeEmail(email.trim())) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "Este correo electrónico ya está registrado."
            );

            return "redirect:/registro";
        }

        if (password.length() < 8) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "La contraseña debe tener al menos 8 caracteres."
            );

            return "redirect:/registro";
        }

        Rol rolUsuario = rolRepository.findByNombre("USUARIO")
                .orElseThrow(() -> new IllegalStateException(
                        "No se encontró el rol USUARIO en la base de datos."
                ));

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre.trim());
        usuario.setEmail(email.trim());
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setActivo(true);
        usuario.setRol(rolUsuario);

        usuarioService.guardarUsuario(usuario);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "Tu cuenta fue creada correctamente. Ya puedes iniciar sesión."
        );

        return "redirect:/login";
    }
}
