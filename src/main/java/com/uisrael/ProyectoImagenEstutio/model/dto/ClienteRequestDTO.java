package com.uisrael.ProyectoImagenEstutio.model.dto;

import lombok.Data;

@Data
public class ClienteRequestDTO {

	private int id;
	private String nombre; 
	private String correo;
	private String telefono;
	private String observaciones;
	private String creado_en;
	private PedidoRequestDTO fkPedido;
}
