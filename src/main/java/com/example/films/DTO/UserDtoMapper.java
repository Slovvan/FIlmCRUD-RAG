package com.example.films.DTO;

import com.example.films.model.User;
import org.springframework.stereotype.Component;

// UserDtoMapper.java
@Component
public class UserDtoMapper {
    public UserDto toDto(User user) {
        return new UserDto(
                user.getId(),
                user.getNom(),
                user.getEmail(),
                user.getMotDePasse(),
                user.isCarteFidelite(),
                user.getRole()
        );
    }

    public User toEntity(UserDto dto) {
        User user = new User();
        user.setNom(dto.nom());
        user.setEmail(dto.email());
        user.setMotDePasse(dto.motDePasse());
        user.setCarteFidelite(dto.carteFidelite());
        user.setRole(dto.role());
        return user;
    }
}

