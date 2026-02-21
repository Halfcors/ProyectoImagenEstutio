package com.uisrael.ProyectoImagenEstutio.service;

import java.util.List;

import com.uisrael.ProyectoImagenEstutio.model.dto.PedidoRequestDTO;
import com.uisrael.ProyectoImagenEstutio.model.dto.PedidoResponseDTO;


public interface IPedidoServicio {

	List<PedidoResponseDTO> listarPedido();
	void crearPedido(PedidoRequestDTO dto);

}
