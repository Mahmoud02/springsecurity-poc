package com.mahmoud.springsecurity_poc.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String password;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "authority_id")
    private Authority authority;

    public Long getId() {
        return id;
    }
    public Authority getAuthority() {
        return authority;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }

}