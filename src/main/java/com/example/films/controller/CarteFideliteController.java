package com.example.films.controller;

import com.example.films.DTO.CarteFideliteDto;
import com.example.films.service.CarteFideliteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cartes")
public class CarteFideliteController {

    private final CarteFideliteService carteService;

    public CarteFideliteController(CarteFideliteService carteService) {
        this.carteService = carteService;
    }

    @PostMapping("/buy")
    public CarteFideliteDto buyCarte(
            @RequestParam Long userId,
            @RequestParam double reduction
    ) {
        return carteService.buyCarte(userId, reduction);
    }

}
