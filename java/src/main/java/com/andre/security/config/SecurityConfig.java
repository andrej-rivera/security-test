package com.andre.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.andre.security.repository.UserRepository;
import com.andre.security.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig{

    // this method configures the security filter chain, which defines how HTTP requests are secured
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf((csrf) -> csrf.disable()) // disable CSRF protection for simplicity (not recommended for production)
            .authorizeHttpRequests((authorize) -> authorize
                .requestMatchers("/", "/login").permitAll() // anyone can access these endpoints
                .requestMatchers(HttpMethod.POST, "/signup").permitAll()
                .requestMatchers("/admin/**", "/admin","/allUsers").hasRole("ADMIN") // only users with ADMIN role can access endpoints starting with /admin
                .anyRequest().authenticated() // all other endpoints require authentication
            )
            .httpBasic(Customizer.withDefaults())
            // .formLogin((authorize) -> authorize
            //     .loginPage("/login") // custom login page specified at /login
            //     .permitAll() // anyone can access the login page
            // )
            .logout((authorize) -> authorize
                .permitAll()); // anyone can access the logout endpoint
        return http.build();
    }

    // this bean defines a custom UserDetailsService that Spring Security will use to load user details from the database during authentication
    @Bean
    CustomUserDetailsService customUserDetailsService(UserRepository userRepository) {
        return new CustomUserDetailsService(userRepository);
    }

    // this bean defines a password encoder that will be used to hash passwords before storing them in the database and to verify passwords during authentication
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}