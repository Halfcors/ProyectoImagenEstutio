package com.uisrael.ProyectoImagenEstutio.controller;

import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import com.uisrael.ProyectoImagenEstutio.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/password")
public class PasswordController {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder encoder;

    public PasswordController(UsuarioRepository usuarioRepo, PasswordEncoder encoder) {
        this.usuarioRepo = usuarioRepo;
        this.encoder = encoder;
    }

    // 1) Mostrar formulario
    @GetMapping("/cambiar")
    public String formCambiarClave() {
        return "usuario/cambiar_clave";
    }

    // 2) Procesar cambio
    @PostMapping("/cambiar")
    public String cambiarClave(@RequestParam String actual,
                               @RequestParam String nueva,
                               @RequestParam String confirmar,
                               Principal principal,
                               RedirectAttributes ra) {

        // Validaciones básicas
        if (nueva == null || nueva.trim().isEmpty()) {
            ra.addFlashAttribute("error", "La nueva contraseña no puede estar vacía.");
            return "redirect:/password/cambiar";
        }
        if (!nueva.equals(confirmar)) {
            ra.addFlashAttribute("error", "La nueva contraseña y la confirmación no coinciden.");
            return "redirect:/password/cambiar";
        }

        // Usuario actual (logueado)
        String username = principal.getName();
        Usuario u = usuarioRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Verificar contraseña actual
        if (!encoder.matches(actual, u.getPasswordHash())) {
            ra.addFlashAttribute("error", "La contraseña actual es incorrecta.");
            return "redirect:/password/cambiar";
        }

        // Guardar nueva contraseña
        u.setPasswordHash(encoder.encode(nueva));
        usuarioRepo.save(u);

        ra.addFlashAttribute("msg", "✅ Contraseña actualizada correctamente.");
        return "redirect:/";
    }
}
