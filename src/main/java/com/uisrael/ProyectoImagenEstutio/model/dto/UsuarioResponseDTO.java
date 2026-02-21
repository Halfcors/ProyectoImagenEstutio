package com.uisrael.ProyectoImagenEstutio.model.dto;

import lombok.Data;

@Data
public class UsuarioResponseDTO {

	private int id;
    private String username;
    private String password;
    private String rol;
}
