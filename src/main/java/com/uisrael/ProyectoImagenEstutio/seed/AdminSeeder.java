package com.uisrael.ProyectoImagenEstutio.seed;

import com.uisrael.ProyectoImagenEstutio.model.Usuario;
import com.uisrael.ProyectoImagenEstutio.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

@Component
public class AdminSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder encoder;

    public AdminSeeder(UsuarioRepository usuarioRepo, PasswordEncoder encoder) {
        this.usuarioRepo = usuarioRepo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        // Si ya existe "admin", no vuelve a crearlo
        if (usuarioRepo.findByUsername("admin").isPresent()) return;

        Usuario u = new Usuario();
        u.setUsername("admin");
        u.setNombre("Administrador");
        u.setCorreo("admin@imprenta.com");
        u.setRol("ADMIN");
        u.setPasswordHash(encoder.encode("admin123"));
        u.setCreadoEn(java.time.LocalDateTime.now()); // importante

        usuarioRepo.save(u);



        System.out.println("✅ Admin creado: user=admin pass=admin123");
    }
}
