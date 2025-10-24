package com.example.films.DTO;

import java.time.LocalDate;

public record SeanceDto(
        Long id,
        String date,
        String heure,
        Long salleId,
        Long filmId
) {}
