package com.example.films.service;

import com.example.films.DTO.CarteFideliteDto;
import com.example.films.DTO.CarteFideliteDtoMapper;
import com.example.films.DTO.FilmDto;
import com.example.films.exception.ResourceNotFoundException;
import com.example.films.model.CarteFidelite;
import com.example.films.model.User;
import com.example.films.repository.CarteFideliteRepository;
import com.example.films.repository.UserRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.module.ResolutionException;
import java.time.LocalDate;

@Service
public class CarteFideliteService {

    private final CarteFideliteRepository carteRepository;
    private final UserRepository userRepository;
    private final CarteFideliteDtoMapper mapper;

    public CarteFideliteService(CarteFideliteRepository carteRepository, UserRepository userRepository, CarteFideliteDtoMapper mapper) {
        this.carteRepository = carteRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Transactional
    public CarteFideliteDto buyCarte(Long userId, double reduction) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Not found"));
        CarteFidelite carte = new CarteFidelite();
        carte.setDateAchat(LocalDate.now());
        carte.setDateExpiration(LocalDate.now().plusYears(1));
        carte.setReduction(reduction);
        carte.setUser(user);
        carteRepository.save(carte);

        return mapper.toDto(carte);
    }
}
