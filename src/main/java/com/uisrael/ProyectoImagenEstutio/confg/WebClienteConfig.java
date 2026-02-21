package com.uisrael.ProyectoImagenEstutio.confg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClienteConfig {

    @Bean
    public WebClient webCliente(WebClient.Builder builder) {
        return builder
                .baseUrl("http://localhost:8081/api") // ✅ AQUI SI VA /api
                .build();
    }
}
