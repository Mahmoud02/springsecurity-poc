package com.mahmoud.springsecurity_poc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class ProjectConfig {


    @Bean
    public UserDetailsService userDetailsService() {
        InMemoryUserDetailsManager  userDetailsService = new InMemoryUserDetailsManager();
        
        UserDetails user = User.withUsername("mahmoud")
                    .password("{noop}12345")
                    .authorities("read")
                    .build();

        userDetailsService.createUser(user);            
        return userDetailsService;
    }
    
    /*
     * This method provides a PasswordEncoder bean that uses a delegating password encoder.
     * The delegating password encoder allows for multiple password encoding strategies,
     * which can be useful for supporting different password formats or algorithms.
     * The "{noop}" prefix in the user creation method indicates that no encoding is applied to
     * the password, meaning it is stored in plain text. This is generally not recommended for
     * production use, but is acceptable for testing or demonstration purposes.
     * Matching is based upon the {id} and the mapping of the id to the PasswordEncoder provided in the constructor.
     */
    @Bean 
    public  PasswordEncoder passwordEncoder() {
         
        PasswordEncoder passwordEncoder =
            PasswordEncoderFactories.createDelegatingPasswordEncoder();
    
        return passwordEncoder; 
    }

    
}
