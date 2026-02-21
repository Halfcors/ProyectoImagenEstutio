package com.uisrael.ProyectoImagenEstutio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.uisrael.ProyectoImagenEstutio.model.Cliente;
import com.uisrael.ProyectoImagenEstutio.repository.ClienteRepository;

@RestController
@RequestMapping("/api/clientes")   // ✅ SOLO UNA VEZ "api"
public class ClienteApiController {

    private final ClienteRepository repo;

    public ClienteApiController(ClienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Cliente> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return repo.save(cliente);
    }
}
