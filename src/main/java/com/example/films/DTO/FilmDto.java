package com.example.films.DTO;

import com.example.films.model.Film;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

    public record FilmDto(Long id, String titre, String genre, int duree,
                          LocalDate dateSortie, double prix) {}
