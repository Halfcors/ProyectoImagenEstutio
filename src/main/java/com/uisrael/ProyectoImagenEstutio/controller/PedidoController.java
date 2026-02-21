package com.uisrael.ProyectoImagenEstutio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.uisrael.ProyectoImagenEstutio.model.Pedido;
import com.uisrael.ProyectoImagenEstutio.repository.PedidoRepository;
import com.uisrael.ProyectoImagenEstutio.repository.ClienteRepository;

@Controller
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;

    public PedidoController(PedidoRepository pedidoRepo, ClienteRepository clienteRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
    }

    // 1) LISTAR PEDIDOS
    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoRepo.findAll());
        return "pedido/listarpedido";
    }


    // 2) FORM NUEVO PEDIDO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("clientes", clienteRepo.findAll()); // IMPORTANTE: nombre "clientes"
        return "pedido/nuevopedido";
    }

    // 3) GUARDAR PEDIDO
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("pedido") Pedido pedido,
                          org.springframework.web.servlet.mvc.support.RedirectAttributes ra) {

        pedidoRepo.save(pedido);
        ra.addFlashAttribute("msg", "✅ Pedido guardado correctamente");
        return "redirect:/pedido/listar";
    }


    // 4) ELIMINAR PEDIDO
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id,
                           org.springframework.web.servlet.mvc.support.RedirectAttributes ra) {

        pedidoRepo.deleteById(id);
        ra.addFlashAttribute("msg", "🗑️ Pedido eliminado correctamente");
        return "redirect:/pedido/listar";
    }

}
