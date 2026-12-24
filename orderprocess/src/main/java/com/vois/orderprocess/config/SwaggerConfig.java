package com.vois.orderprocess.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI orderProcessOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("VOIS Order Processing API")
                        .version("1.0")
                        .description(
                                "Order Processing API secured using OAuth2 and Keycloak"))

                .components(new Components()

                        .addSecuritySchemes(
                                "bearerAuth",

                                new SecurityScheme()
                                        .name("bearerAuth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }
}
