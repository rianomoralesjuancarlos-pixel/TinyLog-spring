package com.sena.tinylog.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(title = "API REST - Sistema de TinyLog", description = "API REST para la gestión de acudientes, "
        + "docentes, directivos y usuarios del sistema de TinyLog.", version = "1.0.0", contact = @Contact(name = "Equipo de Desarrollo ADSO")))

public class OpenApiConfig {

}
