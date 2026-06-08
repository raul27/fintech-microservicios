package com.fintech.cliente_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI clienteServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cliente Service API")
                        .description("Microservicio de gestion de clientes (CRUD). "
                                + "Publica eventos de dominio hacia el cuenta-service mediante RabbitMQ.")
                        .version("v1")
                        .contact(new Contact().name("Equipo Fintech").email("soporte@fintech.com"))
                        .license(new License().name("Apache 2.0")));
    }
}
