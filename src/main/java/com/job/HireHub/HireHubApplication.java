package com.job.HireHub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "HireHub API",
        version = "1.0",
        description = "APIs for Job Listing application"
    )
)
public class HireHubApplication {

	public static void main(String[] args) {
		SpringApplication.run(HireHubApplication.class, args);
	}

}
