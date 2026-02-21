package com.uisrael.ProyectoImagenEstutio.repository;

import com.uisrael.ProyectoImagenEstutio.model.PasswordResetToken;
import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findByToken(String token);

    // Para eliminar tokens anteriores de un usuario cuando generamos uno nuevo
    void deleteByUsuario(Usuario usuario);
}
