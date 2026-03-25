package com.example.maximum_loan.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;

public class OpenApi {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Maximum Loan Decision API")
                        .version("1.0")
                        .description("API for maximum loan amount decision engine"));
    }

}
