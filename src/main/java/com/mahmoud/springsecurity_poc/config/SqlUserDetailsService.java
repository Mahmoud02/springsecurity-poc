package com.mahmoud.springsecurity_poc.config;

import com.mahmoud.springsecurity_poc.entity.User;
import com.mahmoud.springsecurity_poc.repository.UserRepository;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SqlUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public SqlUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
            
        System.out.println("Loaded user: " + user.getEmail() + " with authority: " + user.getAuthority().getName());    
        return new SecurityUser(user);
    }
}