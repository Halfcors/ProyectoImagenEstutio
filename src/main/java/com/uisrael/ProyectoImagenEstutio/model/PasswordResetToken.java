package com.uisrael.ProyectoImagenEstutio.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "password_reset_tokens")
public class PasswordResetToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(nullable = false)
    private LocalDateTime expiracion;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public PasswordResetToken() {}

    public PasswordResetToken(Usuario usuario) {
        this.usuario = usuario;
        this.token = UUID.randomUUID().toString();
        this.expiracion = LocalDateTime.now().plusMinutes(30); // expira en 30 minutos
    }

    // Getters y setters
    public Long getId() { return id; }
    public String getToken() { return token; }
    public LocalDateTime getExpiracion() { return expiracion; }
    public Usuario getUsuario() { return usuario; }

    public void setId(Long id) { this.id = id; }
    public void setToken(String token) { this.token = token; }
    public void setExpiracion(LocalDateTime expiracion) { this.expiracion = expiracion; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
