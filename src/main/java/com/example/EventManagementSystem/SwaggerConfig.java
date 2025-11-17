package com.example.EventManagementSystem;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// OpenAPI / Swagger imports
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // JWT Bearer security scheme
        SecurityScheme bearerAuth = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .in(SecurityScheme.In.HEADER)
                .name("Authorization");

        // Apply bearerAuth to endpoints
        SecurityRequirement securityRequirement = new SecurityRequirement().addList("bearerAuth");

        // API metadata
        Info apiInfo = new Info()
                .title("JWT Authentication API")
                .version("1.0.0")
                .description("JWT-based Authentication and Authorization in Spring Boot 3")
                .contact(new Contact().name("Your Name").email("you@example.com"))
                .license(new License().name("Apache 2.0")
                        .url("https://www.apache.org/licenses/LICENSE-2.0.html"));

        // Servers
        Server localServer = new Server()
                .url("http://localhost:7777")
                .description("Local");

        // Build OpenAPI
        return new OpenAPI()
                .info(apiInfo)
                .addServersItem(localServer)
                .addSecurityItem(securityRequirement)
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", bearerAuth));
    }
}
