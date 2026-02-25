package com.feecollection;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FeeCollectionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FeeCollectionServiceApplication.class, args);
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fee Collection Service API")
                        .version("1.0.0")
                        .description("RESTful API for managing fee collection and receipts"));
    }
}