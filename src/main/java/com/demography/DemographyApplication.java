package com.demography;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import com.demography.service.DataInitializationService;

@SpringBootApplication
public class DemographyApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemographyApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

	@Bean
	public CommandLineRunner run(DataInitializationService dataInitializationService) {
		return args -> {
			System.out.println("Application started. Initializing data...");
			dataInitializationService.initializeData();
			System.out.println("Data initialization complete.");
		};
	}
}
