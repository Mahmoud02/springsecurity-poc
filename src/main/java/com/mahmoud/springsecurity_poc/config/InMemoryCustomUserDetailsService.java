package com.mahmoud.springsecurity_poc.config;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class InMemoryCustomUserDetailsService implements UserDetailsService {

    private final List<UserDetails> users; 

    public InMemoryCustomUserDetailsService(List<UserDetails> users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        return users.stream()
                    .filter(u -> u.getUsername().equals(username)) 
                    .findFirst() 
                    .orElseThrow(() -> new UsernameNotFoundException("User not found")); 
    }
}



