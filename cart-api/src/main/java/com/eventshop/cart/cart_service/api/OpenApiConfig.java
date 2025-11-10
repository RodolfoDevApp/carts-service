package com.eventshop.cart.cart_service.api;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cartOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cart Service API")
                        .description("API del microservicio de carrito")
                        .version("v1"));
    }
}
