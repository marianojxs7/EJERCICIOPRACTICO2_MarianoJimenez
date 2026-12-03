
package com.cineluciernaga.cineluciernaga.controllers;

import com.cineluciernaga.cineluciernaga.domain.Funcion;
import com.cineluciernaga.cineluciernaga.domain.Pelicula;
import com.cineluciernaga.cineluciernaga.domain.Rol;
import com.cineluciernaga.cineluciernaga.domain.Usuario;
import com.cineluciernaga.cineluciernaga.repository.RolRepository;
import com.cineluciernaga.cineluciernaga.service.FuncionService;
import com.cineluciernaga.cineluciernaga.service.PeliculaService;
import com.cineluciernaga.cineluciernaga.service.UsuarioService;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UsuarioService usuarioService;
    private final PeliculaService peliculaService;
    private final FuncionService funcionService;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(
            UsuarioService usuarioService,
            PeliculaService peliculaService,
            FuncionService funcionService,
            RolRepository rolRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioService = usuarioService;
        this.peliculaService = peliculaService;
        this.funcionService = funcionService;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String panel() {
        return "admin/index";
    }

    // GESTIÓN DE PELÍCULAS

    @GetMapping("/peliculas")
    public String listarPeliculas(Model model) {
        model.addAttribute("peliculas", peliculaService.listarPeliculas());
        return "admin/peliculas";
    }

    @GetMapping("/peliculas/nueva")
    public String nuevaPelicula(Model model) {
        model.addAttribute("pelicula", new Pelicula());
        return "admin/formulario-pelicula";
    }

    @PostMapping("/peliculas/guardar")
    public String guardarPelicula(
            @ModelAttribute Pelicula pelicula,
            RedirectAttributes redirectAttributes) {

        peliculaService.guardarPelicula(pelicula);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "La película se guardó correctamente."
        );

        return "redirect:/admin/peliculas";
    }

    @GetMapping("/peliculas/editar/{id}")
    public String editarPelicula(
            @PathVariable Long id,
            Model model) {

        Pelicula pelicula = peliculaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La película no existe."
                ));

        model.addAttribute("pelicula", pelicula);
        return "admin/formulario-pelicula";
    }

    @GetMapping("/peliculas/eliminar/{id}")
    public String eliminarPelicula(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Pelicula pelicula = peliculaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La película no existe."
                ));

        pelicula.setActiva(false);
        peliculaService.guardarPelicula(pelicula);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "La película fue desactivada correctamente."
        );

        return "redirect:/admin/peliculas";
    }

    // GESTIÓN DE FUNCIONES

    @GetMapping("/funciones")
    public String listarFunciones(Model model) {
        model.addAttribute("funciones", funcionService.listarFunciones());
        return "admin/funciones";
    }

    @GetMapping("/funciones/nueva")
    public String nuevaFuncion(Model model) {
        model.addAttribute("funcion", new Funcion());
        model.addAttribute(
                "peliculas",
                peliculaService.listarPeliculasActivas()
        );

        return "admin/formulario-funcion";
    }

    @PostMapping("/funciones/guardar")
    public String guardarFuncion(
            @ModelAttribute Funcion funcion,
            @RequestParam Long peliculaId,
            RedirectAttributes redirectAttributes) {

        Pelicula pelicula = peliculaService.buscarPorId(peliculaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La película no existe."
                ));

        funcion.setPelicula(pelicula);
        funcionService.guardarFuncion(funcion);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "La función se guardó correctamente."
        );

        return "redirect:/admin/funciones";
    }

    @GetMapping("/funciones/editar/{id}")
    public String editarFuncion(
            @PathVariable Long id,
            Model model) {

        Funcion funcion = funcionService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La función no existe."
                ));

        model.addAttribute("funcion", funcion);
        model.addAttribute(
                "peliculas",
                peliculaService.listarPeliculasActivas()
        );

        return "admin/formulario-funcion";
    }

    @GetMapping("/funciones/eliminar/{id}")
    public String eliminarFuncion(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Funcion funcion = funcionService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La función no existe."
                ));

        funcion.setActiva(false);
        funcionService.guardarFuncion(funcion);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "La función fue desactivada correctamente."
        );

        return "redirect:/admin/funciones";
    }

    // GESTIÓN DE USUARIOS

    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "admin/usuarios";
    }

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", rolRepository.findAll());
        return "admin/formulario-usuario";
    }

    @PostMapping("/usuarios/guardar")
    public String guardarUsuario(
            @ModelAttribute Usuario usuario,
            @RequestParam Long rolId,
            RedirectAttributes redirectAttributes) {

        if (usuario.getId() == null
                && usuarioService.existeEmail(usuario.getEmail())) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "El correo electrónico ya está registrado."
            );

            return "redirect:/admin/usuarios/nuevo";
        }

        Rol rol = rolRepository.findById(rolId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El rol no existe."
                ));

        if (usuario.getId() == null) {
            usuario.setPassword(
                    passwordEncoder.encode(usuario.getPassword())
            );
        } else {
            Usuario existente = usuarioService.buscarPorId(usuario.getId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "El usuario no existe."
                    ));

            if (usuario.getPassword() == null
                    || usuario.getPassword().isBlank()) {
                usuario.setPassword(existente.getPassword());
            } else {
                usuario.setPassword(
                        passwordEncoder.encode(usuario.getPassword())
                );
            }
        }

        usuario.setRol(rol);
        usuarioService.guardarUsuario(usuario);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "El usuario se guardó correctamente."
        );

        return "redirect:/admin/usuarios";
    }

    @GetMapping("/usuarios/editar/{id}")
    public String editarUsuario(
            @PathVariable Long id,
            Model model) {

        Usuario usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El usuario no existe."
                ));

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolRepository.findAll());

        return "admin/formulario-usuario";
    }

    @GetMapping("/usuarios/desactivar/{id}")
    public String desactivarUsuario(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El usuario no existe."
                ));

        usuario.setActivo(false);
        usuarioService.guardarUsuario(usuario);

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                "El usuario fue desactivado correctamente."
        );

        return "redirect:/admin/usuarios";
    }
}
