package com.mahmoud.springsecurity_poc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mahmoud.springsecurity_poc.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}