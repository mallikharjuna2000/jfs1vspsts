package com.codegnan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigurer {
	@Bean
	public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth
				// public URLs
				.requestMatchers("/login-check", "/contact").permitAll()
				// Secured URLS(No Roles,Only login)
				.requestMatchers("/balance", "/transfer").authenticated()
				// Block everything else
				.anyRequest().denyAll()).httpBasic(Customizer.withDefaults());
		return http.build();
	}
}
