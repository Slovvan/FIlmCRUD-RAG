package com.example.films.DTO;

import com.example.films.model.Film;
import com.example.films.model.Salle;
import com.example.films.model.Seance;
import org.springframework.stereotype.Component;

import java.text.Format;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
@Component
public class SeanceDtoMapper {

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    public SeanceDto toDto(Seance seance) {
        return new SeanceDto(
                seance.getId(),
                seance.getDate().format(dateFormatter),
                seance.getHeure().format(timeFormatter),
                seance.getSalle().getId(),
                seance.getFilm().getId()
        );
    }

    public Seance toEntity(SeanceDto dto, Salle salle, Film film) {
        Seance seance = new Seance();
        seance.setDate(LocalDate.parse(dto.date(), dateFormatter));
        seance.setHeure(LocalTime.parse(dto.heure(), timeFormatter));
        seance.setSalle(salle);
        seance.setFilm(film);
        return seance;
    }
}




