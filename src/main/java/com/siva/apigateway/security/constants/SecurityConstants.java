package com.siva.apigateway.security.constants;
import org.springframework.stereotype.Component;

@Component
public class SecurityConstants {
	public static final String[] WHITE_LIST_URL = { "/api/v1/auth/", "/api/auth/", "/api/test/", "/v2/api-docs",
			"/v3/api-docs/", "/swagger-resources/", "/configuration/ui", "/configuration/security", "/swagger-ui/",
			"/swagger-ui.html", "/webjars/**", "/authenticate","/v3/api-docs" ,"/swagger-ui/**","/user/swagger-ui/index.html"
			,"/swagger-ui","/swagger-ui.html",
			"/swagger-ui/**",
			"/v3/api-docs",
			"/v3/api-docs/**",
			"/webjars/**",
			"/user/auth/public/singup",
			"/auth/public/singup",
			"/user/swagger-ui/**", "/user/v3/api-docs/**",
			"/product/swagger-ui/**", "/product/v3/api-docs/**",
			"/order/swagger-ui/**", "/order/v3/api-docs/**",
			"/payment/swagger-ui/**", "/payment/v3/api-docs/**"		
	
	};

}