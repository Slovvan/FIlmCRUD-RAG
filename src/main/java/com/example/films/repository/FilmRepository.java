package com.example.films.repository;


import com.example.films.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByTitreContainingIgnoreCase(String titre);
    List<Film> findByGenre(String genre);

}