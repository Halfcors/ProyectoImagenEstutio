package com.uisrael.ProyectoImagenEstutio.service;

public interface PasswordResetService {

    String crearTokenPorCorreo(String correo) throws Exception;

    boolean validarToken(String token);

    void cambiarPassword(String token, String nuevaPassword) throws Exception;
}
