package com.husjp.siau.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI siauOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API SIAU")
                        .description("Documentación de la API del Sistema de Información y Atención al Usuario.")
                        .version("v1.0.0"));
    }
}
