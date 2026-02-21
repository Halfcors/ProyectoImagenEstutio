package com.uisrael.ProyectoImagenEstutio.service;

import com.uisrael.ProyectoImagenEstutio.model.Usuario;

public interface IUsuarioServicio {
    Usuario crearUsuario(Usuario u);
    Usuario resetearClave(Long usuarioId, String nuevaClavePlain);
    String generarClaveTemporal();
}
