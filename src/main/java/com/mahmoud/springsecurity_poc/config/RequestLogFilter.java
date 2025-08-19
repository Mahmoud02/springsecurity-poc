package com.mahmoud.springsecurity_poc.config;

import java.io.IOException;

import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RequestLogFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println("Logging request details...");

        long startTime = System.currentTimeMillis();        
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String queryString = request.getQueryString();  // Optional, can be null    
        String fullUrl = uri + (queryString != null ? "?" + queryString : "");
        System.out.println("Request: " + method + " " + fullUrl);

        filterChain.doFilter(request, response);

        // Log the response status
        int status = response.getStatus();
        System.out.println("Response Status: " + status);

        // Log the time taken to process the request
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        System.out.println("Time taken: " + duration + " ms");

        System.out.println("Request logging completed.");
    }

}
