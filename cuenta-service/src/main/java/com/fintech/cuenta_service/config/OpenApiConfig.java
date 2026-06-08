package com.fintech.cuenta_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cuentaServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cuenta Service API")
                        .description("Microservicio de cuentas y movimientos. "
                                + "Gestiona cuentas, registra movimientos con validacion de saldo y genera "
                                + "reportes de estado de cuenta. Consume eventos de clientes desde RabbitMQ.")
                        .version("v1")
                        .contact(new Contact().name("Equipo Fintech").email("soporte@fintech.com"))
                        .license(new License().name("Apache 2.0")));
    }
}
