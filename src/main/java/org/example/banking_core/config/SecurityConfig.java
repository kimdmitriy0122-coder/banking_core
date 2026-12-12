package org.example.banking_core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        // Параметр strength (от 4 до 31, по умолчанию 10) задает сложность вычислений.
        // Чем выше число, тем дольше хешируется пароль и тем сложнее его взломать.
        return new BCryptPasswordEncoder();
    }
}
