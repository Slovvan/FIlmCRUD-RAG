package com.example.films.DTO;

import com.example.films.model.Role;

// UserDto.java
public record UserDto(
        Long id,
        String nom,
        String email,
        String motDePasse,
        boolean carteFidelite,
        Role role
) {}
