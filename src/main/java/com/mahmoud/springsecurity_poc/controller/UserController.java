package com.mahmoud.springsecurity_poc.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {

    List<String> admins = List.of("admin1", "admin2");
    List<String> clients = List.of("client1", "client2");
  
    @GetMapping("/api/v1/users")
    public List<String> getUsers() {
        return admins;
    }
    @GetMapping("/api/v1/clients")
    public List<String> getClients() {
        return clients;
    }   
}
