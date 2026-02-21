package com.uisrael.ProyectoImagenEstutio.model.dto;

import lombok.Data;

@Data
public class UsuarioRequestDTO {

	private int id;
    private String username;
    private String password;
    private String rol;
}
