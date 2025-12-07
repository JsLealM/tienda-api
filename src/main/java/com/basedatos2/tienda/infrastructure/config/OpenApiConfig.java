package com.basedatos2.tienda.infrastructure.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Tienda Web Api",
                version = "1.0",
                contact = @Contact(
                        name = "JLealM", email = "johanleal2002@gmail.com"
                )
        ),
        servers = @Server(
                url = "http://localhost:8080",
                description = "Desarrollo"
        )
)
@SecurityScheme(
        name = "Bearer Authentication",
        description = "Authentication with Jwt",
        scheme = "bearer",
        bearerFormat = "bearer",
        in = SecuritySchemeIn.HEADER,
        type = SecuritySchemeType.HTTP
)
@Configuration
public class OpenApiConfig {

}
