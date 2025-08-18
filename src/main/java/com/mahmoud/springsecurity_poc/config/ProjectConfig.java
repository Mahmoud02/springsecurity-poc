package com.mahmoud.springsecurity_poc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class ProjectConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        InMemoryUserDetailsManager  userDetailsService = new InMemoryUserDetailsManager();
        
        UserDetails user = User.withUsername("mahmoud")
                    .password("12345")
                    .authorities("read")
                    .build();

        userDetailsService.createUser(user);            
        return userDetailsService;
    }
    /*
     * This is a NoOpPasswordEncoder, which means it does not perform any encoding.
     * It is not recommended for production use as it does not provide any security.
     * documentaion:  https://docs.spring.io/spring-security/reference/features/authentication/password-storage.html#authentication-password-storage-configuration
     */
    @Bean 
    public  PasswordEncoder passwordEncoder() {
         
        return NoOpPasswordEncoder.getInstance(); 
    }

    
}
