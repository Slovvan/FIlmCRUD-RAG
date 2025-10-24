package com.example.films.DTO;

import com.example.films.model.Film;
import org.springframework.stereotype.Component;

@Component
public class FilmDtoMapper {
    public FilmDto toDto(Film film) {
        return new FilmDto(film.getId(), film.getTitre(), film.getGenre(),
                film.getDuree(), film.getDateSortie(), film.getPrix());
    }

    public Film toEntity(FilmDto dto) {
        Film film = new Film();
        film.setTitre(dto.titre());
        film.setGenre(dto.genre());
        film.setDuree(dto.duree());
        film.setDateSortie(dto.dateSortie());
        film.setPrix(dto.prix());
        return film;
    }
}
