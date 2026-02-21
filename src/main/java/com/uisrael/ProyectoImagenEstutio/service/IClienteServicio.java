package com.uisrael.ProyectoImagenEstutio.service;

import java.util.List;

import com.uisrael.ProyectoImagenEstutio.model.dto.ClienteRequestDTO;
import com.uisrael.ProyectoImagenEstutio.model.dto.ClienteResponseDTO;

public interface IClienteServicio {

	List<ClienteResponseDTO> listarCliente();
	void crearCliente(ClienteRequestDTO dto);
}
