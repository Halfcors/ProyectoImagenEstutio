package com.uisrael.ProyectoImagenEstutio.model.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PedidoResponseDTO {
	
	private int id;
    private String tipo;
    private int cantidad;
    private String estado;
    private LocalDate fechaEntrega;
}
