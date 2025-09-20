package com.saurabh.imdb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Main Spring Boot application class for the Movie Database system.
 * Supports both standalone execution and deployment as a WAR file.
 */
@SpringBootApplication
public class MovieApplication extends SpringBootServletInitializer {
	
	/**
	 * Configures the application for WAR deployment.
	 * @param application the SpringApplicationBuilder
	 * @return configured SpringApplicationBuilder
	 */
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(MovieApplication.class);
	}
	
	/**
	 * Main entry point for the application.
	 * @param args command line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(MovieApplication.class, args);
	}
}
