package com.siva.apigateway.security.config;

import java.util.Arrays;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.siva.apigateway.security.constants.SecurityConstants;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GatewayFilter , Ordered   {

	
	@Value("${spring.app.jwtSecret}")
	private String jwtSecret;
	
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		
	    ServerHttpRequest request = exchange.getRequest();
	    String path = request.getPath().toString(); 

	    //  Skip JWT validation for whitelisted URLs
	    if (Arrays.stream(SecurityConstants.WHITE_LIST_URL)
	              .anyMatch(path::startsWith)) {
	        return chain.filter(exchange);// just proceed
	    }


		    if (!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
		      exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
		      return exchange.getResponse().setComplete();
		    }

		    String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
		    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
		      exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
		      return exchange.getResponse().setComplete();
		    }

		    String token = authHeader.substring(7);
		    try {
		    	SecretKey key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));

		    	Jwts.parser()
		        .verifyWith(key)
		        .build()
		        .parseSignedClaims(token)
		        .getPayload();

		    } catch (Exception e) {
		      exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
		      return exchange.getResponse().setComplete();
		    }

		    return chain.filter(exchange);
	}

	@Override
	public int getOrder() {
		return -1;
	}

  
}