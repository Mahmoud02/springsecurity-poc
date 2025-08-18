package com.mahmoud.springsecurity_poc.config;

import java.util.Arrays;

import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationProviderWrongImpl implements AuthenticationProvider {

    /**
     * This method is used to authenticate the user based on the provided username and password.
     * It checks if the username is "mahmoud" and the password is "12345".
     * If the credentials match, it returns an authenticated token; otherwise, it throws an exception.
     *
     * @param authentication The authentication request containing the username and password.
     * @return An authenticated UsernamePasswordAuthenticationToken if credentials are valid.
     * @throws AuthenticationException if authentication fails.
     */
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        if ("belal".equals(username) && "123".equals(password)) { 
            return new UsernamePasswordAuthenticationToken(username, password, Arrays.asList());
        }

        throw new AuthenticationCredentialsNotFoundException("Error in authentication!");    
    }

    /**
     * This method checks if the authentication provider supports the given authentication class.
     * In this case, it returns true for UsernamePasswordAuthenticationToken.     *
     * @param authentication The authentication class to check.
     * @return true if the authentication class is supported, false otherwise.
     */
    @Override
    public boolean supports(Class<?> authenticationType) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authenticationType);
    }

}
