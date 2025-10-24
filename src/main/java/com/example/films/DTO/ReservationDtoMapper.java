package com.example.films.DTO;

import com.example.films.model.Film;
import com.example.films.model.Reservation;
import com.example.films.model.Seance;
import com.example.films.model.User;
import org.springframework.stereotype.Component;

@Component
public class ReservationDtoMapper {
    public ReservationDto toDto(Reservation reservation) {
        return new ReservationDto(
                reservation.getId(),
                reservation.getUser().getId(),
                reservation.getSeance().getId(),
                reservation.getNombrePlaces()
        );
    }

    public Reservation toEntity(ReservationDto dto, User user, Seance seance) {
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setSeance(seance);
        reservation.setNombrePlaces(dto.nombrePlaces());
        return reservation;
    }
}

