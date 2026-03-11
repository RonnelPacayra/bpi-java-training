
package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    //Multiple users configured in memory
    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails user1 = User.withUsername("ronnel")
                .password("{noop}12345")   // {noop} means no password encoder
                .roles("USER")
                .build();

        UserDetails user2 = User.withUsername("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user1, user2);
    }

    //Keep default login page
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                .anyRequest().authenticated()     // all URLs must be authenticated
        );

        http.formLogin(); // show default login page

        return http.build();
    }
}
