package com.mahmoud.springsecurity_poc.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User  {

    @Id
    private int id;
    private String username;
    private String password;
    private String authority;

    public User(String username, String password, String authority) {
        this.username = username;
        this.password = password;
        this.authority = authority;
    }
    
    public int getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }
    public String getUsername() {
        return username;
    }

    public String getAuthority() {
        return authority;
    }
           
}
