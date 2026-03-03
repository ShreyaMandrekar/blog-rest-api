package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;



@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        .csrf(csrf->csrf.disable())
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/auth/register").permitAll()
                .requestMatchers("/auth/admin").hasRole("ADMIN")
               .requestMatchers("/auth/home").permitAll()// Allow public access
                .requestMatchers("/blog").hasRole("USER")
                .requestMatchers("/blogs").hasAnyRole("ADMIN","USER")
                .requestMatchers("/blogs/{id}").hasAnyRole("ADMIN","USER")
                .anyRequest().authenticated() 
            )
            .httpBasic(withDefaults()); // Use api login
        return http.build();
    }

	
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();

	}

 

}