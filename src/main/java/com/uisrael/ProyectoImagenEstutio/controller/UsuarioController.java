package com.uisrael.ProyectoImagenEstutio.controller;

import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import com.uisrael.ProyectoImagenEstutio.repository.UsuarioRepository;
import com.uisrael.ProyectoImagenEstutio.service.PasswordResetService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordResetService passwordResetService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /* =====================================================
       ===============  ADMINISTRACIÓN USUARIOS  ============
       ===================================================== */

    @GetMapping("/listar")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "usuario/listarusuario";
    }

    @GetMapping("/registrar")
    public String registrarForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/registrar";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute("usuario") Usuario usuario,
                                 RedirectAttributes ra,
                                 Model model) {

        try {

            if (usuario.getUsername() == null || usuario.getUsername().trim().isEmpty()) {
                model.addAttribute("error", "El username es obligatorio");
                return "usuario/registrar";
            }

            if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
                model.addAttribute("error", "La contraseña es obligatoria");
                return "usuario/registrar";
            }

            if (usuario.getRol() == null || usuario.getRol().trim().isEmpty()) {
                model.addAttribute("error", "Debe seleccionar un rol");
                return "usuario/registrar";
            }

            usuario.setUsername(usuario.getUsername().trim());

            if (usuarioRepository.findByUsername(usuario.getUsername()).isPresent()) {
                model.addAttribute("error", "Ya existe un usuario con ese username");
                return "usuario/registrar";
            }

            usuario.setPasswordHash(passwordEncoder.encode(usuario.getPassword()));

            if (usuario.getCreadoEn() == null) {
                usuario.setCreadoEn(LocalDateTime.now());
            }

            usuarioRepository.save(usuario);

            ra.addFlashAttribute("msg", "Usuario creado correctamente");
            return "redirect:/usuario/listar";

        } catch (Exception ex) {
            model.addAttribute("error", "Error al guardar usuario: " + ex.getMessage());
            return "usuario/registrar";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id,
                                  RedirectAttributes ra) {

        try {

            if (!usuarioRepository.existsById(id)) {
                ra.addFlashAttribute("error", "Usuario no encontrado");
                return "redirect:/usuario/listar";
            }

            usuarioRepository.deleteById(id);

            ra.addFlashAttribute("msg", "Usuario eliminado correctamente");

        } catch (Exception ex) {
            ra.addFlashAttribute("error", "Error al eliminar usuario: " + ex.getMessage());
        }

        return "redirect:/usuario/listar";
    }

    /* =====================================================
       =============== RESET DESDE ADMIN ===================
       ===================================================== */

    @GetMapping("/{id}/reset-clave")
    public String mostrarResetDesdeAdmin(@PathVariable Long id,
                                         Model model,
                                         RedirectAttributes ra) {

        Usuario usuario = usuarioRepository.findById(id).orElse(null);

        if (usuario == null) {
            ra.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuario/listar";
        }

        model.addAttribute("usuarioId", usuario.getId());
        model.addAttribute("username", usuario.getUsername());

        return "usuario/reset_clave";  
    }

    @PostMapping("/{id}/reset-clave")
    public String procesarResetDesdeAdmin(@PathVariable Long id,
                                          @RequestParam String nueva,
                                          @RequestParam String confirmar,
                                          RedirectAttributes ra) {

        Usuario usuario = usuarioRepository.findById(id).orElse(null);

        if (usuario == null) {
            ra.addFlashAttribute("error", "Usuario no encontrado");
            return "redirect:/usuario/listar";
        }

        if (!nueva.equals(confirmar)) {
            ra.addFlashAttribute("error", "Las contraseñas no coinciden");
            return "redirect:/usuario/" + id + "/reset-clave";
        }

        usuario.setPasswordHash(passwordEncoder.encode(nueva));
        usuarioRepository.save(usuario);

        ra.addFlashAttribute("msg", "Contraseña actualizada correctamente");
        return "redirect:/usuario/listar";
    }

    /* =====================================================
       ===============  OLVIDO / RESET POR TOKEN ===========
       ===================================================== */

    @GetMapping("/olvido-clave")
    public String olvidoClave() {
        return "usuario/olvido_clave";
    }

    @PostMapping("/recuperar")
    public String recuperar(@RequestParam String correo, Model model) {

        try {

            String token = passwordResetService.crearTokenPorCorreo(correo);

            model.addAttribute("msg",
                    "Si el correo existe, se han enviado instrucciones para restablecer la contraseña.");

            if (token != null && !token.isBlank()) {
                model.addAttribute("demoLink", "/usuario/reset?token=" + token);
            }

            return "usuario/olvido_clave";

        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            return "usuario/olvido_clave";
        }
    }

    @GetMapping("/reset")
      public String mostrarFormReset(@RequestParam(required = false) String token,
                                   Model model) {

        if (token == null || !passwordResetService.validarToken(token)) {
            model.addAttribute("error", "Token inválido o expirado");
            return "usuario/olvido_clave";  // 👈 CAMBIO AQUÍ
        }

        model.addAttribute("token", token);
        return "usuario/reset_clave_form";
    }

    @PostMapping("/reset")
    public String procesarReset(@RequestParam String token,
                                @RequestParam String password,
                                Model model) {

        try {

            passwordResetService.cambiarPassword(token, password);

            model.addAttribute("msg", "Contraseña actualizada correctamente. Inicie sesión.");
            return "usuario/login";

        } catch (Exception ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("token", token);
            return "usuario/reset_clave_form";
        }
    }
}