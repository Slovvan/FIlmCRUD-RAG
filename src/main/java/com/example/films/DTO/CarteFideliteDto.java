package com.example.films.DTO;

import java.time.LocalDate;


public record CarteFideliteDto(
        Long id,
        LocalDate dateAchat,
        LocalDate dateExpiration,
        double reduction,
        Long userId
) {}
