package com.proyectojane.productosss.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Productos - Tienda de Jane 🥤")
                        .version("1.0")
                        .description("Documentación de los endpoints para gestionar el inventario de bebidas y abarrotes."));
    }
}