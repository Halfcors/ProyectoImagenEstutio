package com.uisrael.ProyectoImagenEstutio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.uisrael.ProyectoImagenEstutio.model.Cliente;
import com.uisrael.ProyectoImagenEstutio.repository.ClienteRepository;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteRepository clienteRepo;

    public ClienteController(ClienteRepository clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    // =========================
    // LISTAR (solo activos)
    // =========================
    @GetMapping("/listar")
    public String listar(Model model, HttpServletRequest request) {

        // 🔹 Solo clientes activos (borrado lógico)
        List<Cliente> list = clienteRepo.findByActivoTrue();
        model.addAttribute("clientes", list);

        // 🔹 Verificar si es ADMIN
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = false;
        if (auth != null && auth.getAuthorities() != null) {
            isAdmin = auth.getAuthorities().stream()
                .map(gr -> gr.getAuthority() == null ? "" : gr.getAuthority().toUpperCase())
                .anyMatch(role -> role.equals("ADMIN") 
                        || role.equals("ROLE_ADMIN") 
                        || role.endsWith("_ADMIN") 
                        || role.endsWith("ADMIN"));
        }
        model.addAttribute("isAdmin", isAdmin);

        // 🔹 Pasar CSRF manualmente a la vista
        org.springframework.security.web.csrf.CsrfToken csrf =
                (org.springframework.security.web.csrf.CsrfToken) request.getAttribute("_csrf");
        model.addAttribute("_csrf", csrf);

        return "cliente/listarcliente";
    }

    // =========================
    // FORM NUEVO
    // =========================
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "cliente/nuevocliente";
    }

    // =========================
    // GUARDAR
    // =========================
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("cliente") Cliente cliente,
                          RedirectAttributes ra,
                          Model model) {
        try {

            String correo = cliente.getCorreo() != null
                    ? cliente.getCorreo().trim().toLowerCase()
                    : null;

            String telefono = cliente.getTelefono() != null
                    ? cliente.getTelefono().trim()
                    : null;

            if (correo != null && clienteRepo.existsByCorreo(correo)) {
                model.addAttribute("error", "El correo ya está registrado");
                model.addAttribute("cliente", cliente);
                return "cliente/nuevocliente";
            }

            if (telefono != null && clienteRepo.existsByTelefono(telefono)) {
                model.addAttribute("error", "El teléfono ya está registrado");
                model.addAttribute("cliente", cliente);
                return "cliente/nuevocliente";
            }

            // 🔹 Guardar como activo por defecto
            cliente.setActivo(true);
            clienteRepo.save(cliente);

            ra.addFlashAttribute("msg", "Cliente registrado correctamente");
            return "redirect:/cliente/listar";

        } catch (Exception e) {
            model.addAttribute("error", "Error al registrar cliente: " + e.getMessage());
            model.addAttribute("cliente", cliente);
            return "cliente/nuevocliente";
        }
    }

    // =========================
    // ELIMINAR (BORRADO LÓGICO)
    // =========================
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try {

            Cliente cliente = clienteRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

            // 🔹 Borrado lógico
            cliente.setActivo(false);
            clienteRepo.save(cliente);

            ra.addFlashAttribute("msg", "🗑️ Cliente eliminado correctamente");

        } catch (Exception ex) {
            ra.addFlashAttribute("error", "Error al eliminar: " + ex.getMessage());
        }

        return "redirect:/cliente/listar";
    }
}