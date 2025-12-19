package com.manaBazar.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

        @Bean
        public OpenAPI openAPI() {
                Server server = new Server().url("http://10.15.13.65:5000");
                return new OpenAPI()
                                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                                .components(new Components().addSecuritySchemes("Bearer Authentication",
                                                createAPIKeyScheme()))
                                .info(new Info()
                                                .title("Brick Flow API")
                                                .description("REST API documentation for Mana Bazaar Backend")
                                                .version("1.0.0")
                                                .contact(new Contact()
                                                                .name("Mana Bazar")
                                                                .email("premnandyala1@gmail.com")
                                                                .url("https://www.machint.com"))
                                                .license(new License()
                                                                .name("License pf API")
                                                                .url("API License Url")))
                                .addServersItem(server);
        }

        private SecurityScheme createAPIKeyScheme() {
                return new SecurityScheme().type(SecurityScheme.Type.HTTP)
                                .bearerFormat("JWT")
                                .scheme("bearer");
        }

}
