package com.uisrael.ProyectoImagenEstutio.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.ProyectoImagenEstutio.model.dto.ClienteRequestDTO;
import com.uisrael.ProyectoImagenEstutio.model.dto.ClienteResponseDTO;
import com.uisrael.ProyectoImagenEstutio.service.IClienteServicio;

@Service
public class ClienteServicioImpl implements IClienteServicio {

    private final WebClient webCliente;

    // constructor
    public ClienteServicioImpl(WebClient webCliente) {
        this.webCliente = webCliente;
    }

    @Override
    public List<ClienteResponseDTO> listarCliente() {
        return webCliente.get()
                .uri("/clientes") // ✅ plural
                .retrieve()
                .bodyToFlux(ClienteResponseDTO.class)
                .collectList()
                .block();
    }

    @Override
    public void crearCliente(ClienteRequestDTO dto) {
        webCliente.post()
                .uri("/clientes") // ✅ plural
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
