package com.mahmoud.springsecurity_poc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
public class SecurityFiltersConfigure {

    
    
    private final CustomAuthenticationProvider customAuthenticationProvider;
    
    public SecurityFiltersConfigure(CustomAuthenticationProvider customAuthenticationProvider) {
        this.customAuthenticationProvider = customAuthenticationProvider;
    }
    /*
     * This method configures the security filter chain for the application.
     * It sets up HTTP Basic authentication and requires authentication for all requests.
     * The 'withDefaults()' method is used to apply default configurations for HTTP Basic authentication.
     * The 'authorizeHttpRequests' method is used to specify that any request must be authenticated.
     * * Note: This configuration allows all requests to be authenticated, which is suitable for development
     * and testing purposes. In a production environment, you might want to restrict access to certain
     */

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authenticationProvider(customAuthenticationProvider)
            .httpBasic(withDefaults())
            .addFilterBefore(new RequestLogFilter(), UsernamePasswordAuthenticationFilter.class)
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/api/v1/users").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/clients").hasAuthority("CLIENT")
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
