package com.uisrael.ProyectoImagenEstutio.repository;

import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username);

    // 🔐 PARA RECUPERAR CONTRASEÑA
    Optional<Usuario> findByCorreo(String correo);
}
