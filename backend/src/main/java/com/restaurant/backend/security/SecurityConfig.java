package com.restaurant.backend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // Tắt CSRF vì hiện tại bạn làm REST API với Postman/React
                .csrf(csrf -> csrf.disable())

                // Cấu hình quyền truy cập API
                .authorizeHttpRequests(auth -> auth

                        // API public: không cần đăng nhập
                        .requestMatchers(
                                "/api/v1/auth/register"
                        ).permitAll()

                        // Tất cả API còn lại bắt buộc phải đăng nhập
                        .anyRequest().authenticated()
                );


        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

//
//    public static void main(String[] args) {
//
//        BCryptPasswordEncoder encoder =
//                new BCryptPasswordEncoder();
//
//        System.out.println(
//                encoder.encode("12345678")
//        );
//    }

}
