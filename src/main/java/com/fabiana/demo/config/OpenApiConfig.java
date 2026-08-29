package com.fabiana.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Demo - Gestión de Productos (CRUD de Prueba)")
                        .version("1.0.0")
                        .description("API REST para la gestión de productos con operaciones CRUD completas y documentación interactiva vía Swagger UI.")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("soporte@fabiana.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org")));
    }
}
