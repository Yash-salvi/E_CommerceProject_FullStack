package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {
	@Value("${origin:https://e-commerce-project-full-stack.vercel.app}")
	private String origin;
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    List<String> allowedOrigins = Arrays.stream(origin.split(","))
	            .map(String::trim)
	            .filter(s -> !s.isEmpty())
	            .map(s -> s.endsWith("/") ? s.substring(0, s.length() - 1) : s)
	            .map(s -> (s.startsWith("http://") || s.startsWith("https://")) ? s : "https://" + s)
	            .collect(Collectors.toCollection(ArrayList::new));

	    CorsConfiguration config = new CorsConfiguration();
	    config.setAllowedOrigins(allowedOrigins);
	    config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
	    config.setAllowedHeaders(List.of("*"));
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration("/**", config);

	    return source;
	}
}
