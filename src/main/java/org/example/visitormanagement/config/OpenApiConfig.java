package org.example.visitormanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI visitorOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Visitor Management API")
                        .description("REST API for managing visitors")
                        .version("1.0"));
    }
}
