package com.example.films.DTO;

import com.example.films.model.CarteFidelite;
import com.example.films.model.User;
import org.springframework.stereotype.Component;

@Component
public class CarteFideliteDtoMapper {

    public CarteFideliteDto toDto(CarteFidelite carte) {
        return new CarteFideliteDto(
                carte.getId(),
                carte.getDateAchat(),
                carte.getDateExpiration(),
                carte.getReduction(),
                carte.getUser().getId()
        );
    }

    public CarteFidelite toEntity(CarteFideliteDto dto, User user) {
        CarteFidelite carte = new CarteFidelite();
        carte.setDateAchat(dto.dateAchat());
        carte.setDateExpiration(dto.dateExpiration());
        carte.setReduction(dto.reduction());
        carte.setUser(user);
        return carte;
    }
}
