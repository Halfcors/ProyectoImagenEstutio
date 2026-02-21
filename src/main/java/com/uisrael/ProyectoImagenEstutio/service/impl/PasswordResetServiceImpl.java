package com.uisrael.ProyectoImagenEstutio.service.impl;

import com.uisrael.ProyectoImagenEstutio.model.PasswordResetToken;
import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import com.uisrael.ProyectoImagenEstutio.repository.PasswordResetTokenRepository;
import com.uisrael.ProyectoImagenEstutio.repository.UsuarioRepository;
import com.uisrael.ProyectoImagenEstutio.service.PasswordResetService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class PasswordResetServiceImpl implements PasswordResetService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Mailtrap / SMTP
    @Autowired
    private JavaMailSender mailSender;

    // ✅ lo tomamos de application.properties: app.url=http://localhost:8081
    @Value("${app.url:http://localhost:8081}")
    private String appUrl;

    @Override
    public String crearTokenPorCorreo(String correo) throws Exception {

        if (correo == null) {
            return "OK"; // no revelar detalles
        }

        correo = correo.trim().toLowerCase();

        if (correo.isEmpty()) {
            return "OK";
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(correo);

        // ✅ Modo real: no decir "correo no registrado"
        if (usuarioOpt.isEmpty()) {
            return "OK";
        }

        Usuario usuario = usuarioOpt.get();

        // ✅ requiere transacción (por eso @Transactional)
        tokenRepository.deleteByUsuario(usuario);

        PasswordResetToken token = new PasswordResetToken(usuario);
        tokenRepository.save(token);

        // ✅ Link real que llegará al correo
        String resetLink = appUrl + "/usuario/reset?token=" + token.getToken();

        // ✅ Enviar correo
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(usuario.getCorreo());
        message.setSubject("Recuperación de contraseña");
        message.setText(
                "Hola " + usuario.getUsername() + ",\n\n" +
                "Recibimos una solicitud para restablecer tu contraseña.\n" +
                "Haz clic en el siguiente enlace:\n\n" +
                resetLink + "\n\n" +
                "Si tú no solicitaste esto, ignora este mensaje."
        );

        mailSender.send(message);

        // ✅ Modo real: no devolvemos el token al navegador
        return "OK";
    }

    @Override
    public boolean validarToken(String token) {

        if (token == null || token.trim().isEmpty()) {
            return false;
        }

        Optional<PasswordResetToken> tokenOpt = tokenRepository.findByToken(token.trim());

        if (tokenOpt.isEmpty()) {
            return false;
        }

        return tokenOpt.get().getExpiracion().isAfter(LocalDateTime.now());
    }

    @Override
    public void cambiarPassword(String tokenStr, String nuevaPassword) throws Exception {

        if (tokenStr == null || tokenStr.trim().isEmpty()) {
            throw new Exception("Token inválido");
        }

        if (nuevaPassword == null || nuevaPassword.trim().isEmpty()) {
            throw new Exception("La contraseña no puede estar vacía");
        }

        Optional<PasswordResetToken> tokenOpt = tokenRepository.findByToken(tokenStr.trim());

        if (tokenOpt.isEmpty()) {
            throw new Exception("Token inválido");
        }

        PasswordResetToken token = tokenOpt.get();

        if (token.getExpiracion().isBefore(LocalDateTime.now())) {
            tokenRepository.delete(token);
            throw new Exception("Token expirado");
        }

        Usuario usuario = token.getUsuario();
        usuario.setPasswordHash(passwordEncoder.encode(nuevaPassword));
        usuarioRepository.save(usuario);

        // eliminar token usado
        tokenRepository.delete(token);
    }
}
