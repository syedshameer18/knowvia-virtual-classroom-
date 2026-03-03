package com.knowvia.knowvia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // 🔥 Disable CSRF for API + multipart requests
            .csrf(csrf -> csrf.disable())

            // 🔥 Allow CORS if frontend runs separately
            .cors(Customizer.withDefaults())

            .authorizeHttpRequests(auth -> auth

                // Static resources (css, js, images)
                .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()

                // Allow HTML pages
                .requestMatchers("/*.html", "/**/*.html").permitAll()

                // Allow uploads folder
                .requestMatchers("/uploads/**").permitAll()

                // Allow all API calls (for now)
                .requestMatchers("/api/**").permitAll()

                // Everything else allowed (since you are not using login yet)
                .anyRequest().permitAll()
            )

            .httpBasic(httpBasic -> httpBasic.disable())
            .formLogin(form -> form.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}