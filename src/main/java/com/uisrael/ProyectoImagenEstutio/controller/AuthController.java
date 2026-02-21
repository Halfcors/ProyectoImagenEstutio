package com.uisrael.ProyectoImagenEstutio.controller;

import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import com.uisrael.ProyectoImagenEstutio.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
public class AuthController {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder encoder;

    public AuthController(UsuarioRepository usuarioRepo, PasswordEncoder encoder) {
        this.usuarioRepo = usuarioRepo;
        this.encoder = encoder;
    }

    // ✅ IMPORTANTE: Spring Security usa /login
    @GetMapping("/login")
    public String login() {
        return "usuario/login";
    }

    @GetMapping("/registrar")
    public String registrarForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/registrar";
    }

    @PostMapping("/registrar")
    public String registrarGuardar(@ModelAttribute("usuario") Usuario usuario,
                                   RedirectAttributes ra) {

    	usuario.setRol("OPERADOR"); // registro público = empleado
        usuario.setCreadoEn(LocalDateTime.now());

        // 🔐 guardar hash
        usuario.setPasswordHash(encoder.encode(usuario.getPassword()));
        usuario.setPassword(null);

        usuarioRepo.save(usuario);

        ra.addFlashAttribute("msg", "✅ Usuario creado correctamente.");
        return "redirect:/usuario/listar";

    }
}
