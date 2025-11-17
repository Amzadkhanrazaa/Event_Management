/*
 * package com.example.EventManagementSystem.config;
 * 
 * import org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.Configuration; import
 * org.springframework.security.authentication.AuthenticationManager; import
 * org.springframework.security.config.annotation.authentication.configuration.
 * AuthenticationConfiguration; import
 * org.springframework.security.config.http.SessionCreationPolicy; import
 * org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import
 * org.springframework.security.crypto.password.PasswordEncoder; import
 * org.springframework.security.web.SecurityFilterChain; import
 * org.springframework.security.web.authentication.
 * UsernamePasswordAuthenticationFilter; import
 * org.springframework.security.config.annotation.web.builders.HttpSecurity;
 * import org.springframework.security.config.annotation.web.configuration.
 * EnableWebSecurity;
 * 
 * @Configuration
 * 
 * @EnableWebSecurity public class SecurityConfig {
 * 
 * private final JwtAuthFilter jwtAuthFilter;
 * 
 * public SecurityConfig(JwtAuthFilter jwtAuthFilter) { this.jwtAuthFilter =
 * jwtAuthFilter; }
 * 
 * @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws
 * Exception { http.csrf(csrf -> csrf.disable()) .sessionManagement(sess ->
 * sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
 * .authorizeHttpRequests(auth -> auth // Allow Swagger and API docs without
 * authentication .requestMatchers("/v3/api-docs/**", "/swagger-ui/**",
 * "/swagger-ui.html").permitAll() // Allow authentication endpoints
 * .requestMatchers("/api/auth/**").permitAll() // Admin endpoints require ADMIN
 * role .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN") // All
 * other endpoints require authentication .anyRequest().authenticated() );
 * 
 * // Add JWT filter before UsernamePasswordAuthenticationFilter
 * http.addFilterBefore(jwtAuthFilter,
 * UsernamePasswordAuthenticationFilter.class);
 * 
 * return http.build(); }
 * 
 * @Bean public PasswordEncoder passwordEncoder() { return new
 * BCryptPasswordEncoder(); }
 * 
 * @Bean public AuthenticationManager
 * authenticationManager(AuthenticationConfiguration authConfig) throws
 * Exception { return authConfig.getAuthenticationManager(); } }
 */
package com.example.EventManagementSystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth
				// allow Swagger/OpenAPI
				.requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

				// DEV ONLY: open your APIs
				.requestMatchers("/bookings/**", "/events/**").permitAll()

				// everything else requires auth
				.anyRequest().authenticated())
				// DEV ONLY: ignore CSRF for your API paths so POST/PUT/DELETE work from
				// Swagger/REST clients
				.csrf(csrf -> csrf.ignoringRequestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/bookings/**",
						"/events/**"))
				.httpBasic(); // keep or remove; doesn't affect permitted endpoints

		return http.build();
	}
}
