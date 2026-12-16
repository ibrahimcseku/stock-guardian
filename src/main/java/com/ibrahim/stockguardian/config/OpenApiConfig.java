package com.ibrahim.stockguardian.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
 @Bean OpenAPI stockGuardianOpenApi() {
  return new OpenAPI().info(new Info().title("AI Stock Profit Guardian API").version("v1")
   .description("Phase 0/1 stock position management and calculation API."));
 }
}