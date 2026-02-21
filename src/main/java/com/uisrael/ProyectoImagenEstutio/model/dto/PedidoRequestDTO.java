package com.uisrael.ProyectoImagenEstutio.model.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PedidoRequestDTO {

	private int id;
    private String tipo;
    private int cantidad;
    private boolean estado;
    private LocalDate fechaEntrega;
}
