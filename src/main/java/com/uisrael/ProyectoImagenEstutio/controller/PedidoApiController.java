package com.uisrael.ProyectoImagenEstutio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.uisrael.ProyectoImagenEstutio.model.Pedido;
import com.uisrael.ProyectoImagenEstutio.repository.PedidoRepository;

@RestController
@RequestMapping("/api/pedidos")

public class PedidoApiController {

    private final PedidoRepository repo;

    public PedidoApiController(PedidoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Pedido> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        return repo.save(pedido);
    }
}
