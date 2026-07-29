package com.arushi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	OpenAPI customOpenAPI() {
		return new OpenAPI()
				.info(
						new Info()
						.title("Job Application Tracker API")
						.version("1.0")
						.description("REST API for managing job applications using Spring Boot and Oracle Database.")
						.contact(
								new Contact()
								.name("Arushi")
								.email("jarushi911@gmail.com")
								)
				);
	}
}
