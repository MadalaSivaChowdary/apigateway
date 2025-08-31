package com.siva.apigateway.security.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;






@Configuration
public class GatewayConfig {

	@Autowired
	private JwtAuthenticationFilter customLoggingFilter;

	@Bean
	RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()
				
				  
				 
				
				  .route("product-service", r -> r.path("/product/**") .filters(f ->
				  f.filter(customLoggingFilter)).uri("lb://PRODUCT"))
				 
				
				  .route("user-service", r -> r .path("/user/**") 
						  .filters(f -> f.filter(customLoggingFilter))
				  .uri("lb://USER"))
				

				.route("order-service",
						r -> r.path("/order/**")
								.filters(f -> f.filter(customLoggingFilter)).uri("lb://ORDER"))

				.route("payment-service",
						r -> r.path("/payment/**")
								.filters(f -> f.filter(customLoggingFilter)).uri("lb://PAYMENT"))

				.build();
	}
	
	@Bean
	 CorsWebFilter corsWebFilter() {
	    CorsConfiguration config = new CorsConfiguration();
	    config.setAllowedOrigins(List.of("http://localhost:5173")); 
	    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    config.setAllowedHeaders(List.of("*"));
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);

	    return new CorsWebFilter(source);
	}


}