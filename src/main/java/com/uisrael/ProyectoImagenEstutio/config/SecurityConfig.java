package com.uisrael.ProyectoImagenEstutio.config;

import com.uisrael.ProyectoImagenEstutio.service.UsuarioDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authProvider(UsuarioDetailsService uds, PasswordEncoder encoder) {
        DaoAuthenticationProvider p = new DaoAuthenticationProvider();
        p.setUserDetailsService(uds);
        p.setPasswordEncoder(encoder);
        return p;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // ✅ Modo académico: permite POST públicos (recuperación)
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // ✅ PÚBLICO: Login + recursos estáticos
                .requestMatchers(
                        "/login",
                        "/assets/**",
                        "/dist/**",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/static/**"
                ).permitAll()

                // ✅ PÚBLICO: Recuperación de contraseña (desde pantalla inicial)
                // IMPORTANTE: debe ir ANTES de /usuario/**
                .requestMatchers(
                        "/usuario/olvido-clave",
                        "/usuario/recuperar",
                        "/usuario/reset"
                ).permitAll()

                // ✅ HOME: cualquier usuario logueado
                .requestMatchers("/").authenticated()

                // ✅ GESTIÓN DE USUARIOS: SOLO ADMIN
                // (esto NO bloquea olvido-clave porque arriba ya se permitió)
                .requestMatchers("/usuario/**").hasRole("ADMIN")

                // ✅ CLIENTES: ADMIN u OPERADOR pueden listar/crear
                .requestMatchers(
                        "/cliente/listar",
                        "/cliente/nuevo",
                        "/cliente/guardar"
                ).hasAnyRole("ADMIN", "OPERADOR")

                // ✅ CLIENTES eliminar: SOLO ADMIN
                .requestMatchers("/cliente/eliminar/**").hasRole("ADMIN")

                // ✅ PEDIDOS: ADMIN u OPERADOR
                .requestMatchers("/pedido/**").hasAnyRole("ADMIN", "OPERADOR")

                // ✅ Cualquier otra ruta requiere login
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            );

        return http.build();
    }
}
