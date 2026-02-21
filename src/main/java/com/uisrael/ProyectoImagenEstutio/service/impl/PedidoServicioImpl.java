package com.uisrael.ProyectoImagenEstutio.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.ProyectoImagenEstutio.model.dto.PedidoRequestDTO;
import com.uisrael.ProyectoImagenEstutio.model.dto.PedidoResponseDTO;
import com.uisrael.ProyectoImagenEstutio.service.IPedidoServicio;

@Service
public class PedidoServicioImpl implements IPedidoServicio{

	private final WebClient webCliente;
	
	
	//constructor
	public PedidoServicioImpl(WebClient webCliente) {
		super();
		this.webCliente = webCliente;
	}

	
	//metodos
	
	//listar 
	@Override
	public List<PedidoResponseDTO> listarPedido() {
		return webCliente.get().uri("/pedido").retrieve().bodyToFlux(PedidoResponseDTO.class).collectList().block();
	}


	@Override
	public void crearPedido(PedidoRequestDTO dto) {
		webCliente.post().uri("/pedidos").bodyValue(dto).retrieve().toBodilessEntity().block();
		
	}


	
}
