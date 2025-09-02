package com.cybage.demo.CBT;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "CBT Shopping App REST Api Documentation",
				description = "CBT Shopping App Microservice REST API Documentation.",
				version = "v1",
				contact = @Contact(
						name = "Chinmay Rele",
						email = "chinmayre@cybage.com",
						url = "http://localhost:8080/"
				),
				license = @License(
						name = "Gradle",
						url = "http://localhost:8080/"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "CBT Shopping App Microservice REST API Documentation",
				url = "http://localhost:8080/swagger-ui/index.html"
		)
)
public class CbtAssignmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(CbtAssignmentApplication.class, args);
	}

	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}
}
