package com.example.onetoone.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI oneToOneOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student ↔ Card API")
                        .description("Spring Boot demo with a one-to-one relationship between Student and Card")
                        .version("v1"));
    }
}
