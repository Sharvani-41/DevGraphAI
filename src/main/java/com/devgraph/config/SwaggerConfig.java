package com.devgraph.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI devGraphOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("DevGraph AI API")
                        .description("AI Powered Career Intelligence Platform")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Sharvani")
                                .email("your-email@example.com")))

                .externalDocs(new ExternalDocumentation()
                        .description("GitHub Repository")
                        .url("https://github.com/Sharvani-41/DevGraphAI"));
    }
}
