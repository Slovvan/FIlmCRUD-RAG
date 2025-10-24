package com.example.films.service;

import com.example.films.DTO.*;
import com.example.films.model.Film;
import com.example.films.model.Reservation;
import com.example.films.model.Seance;
import com.example.films.model.User;
import com.example.films.repository.FilmRepository;
import com.example.films.repository.ReservationRepository;
import com.example.films.repository.SeanceRepository;
import com.example.films.repository.UserRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationDtoMapper mapper;
    private final UserRepository userRepository;
    private final SeanceRepository seanceRepository;

    public ReservationService(ReservationRepository reservationRepository, ReservationDtoMapper mapper, UserRepository userRepository, SeanceRepository seanceRepositor) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.seanceRepository = seanceRepositor;
        this.mapper = mapper;
    }

    public List<ReservationDto> getAllReservations() {
        return reservationRepository.findAll().stream().map(mapper::toDto)
                .toList();
    }

    public ReservationDto getReservationById(Long id) throws ChangeSetPersister.NotFoundException {
        return reservationRepository.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
    }

    public ReservationDto createReservation(ReservationDto dto) throws ChangeSetPersister.NotFoundException{
        User utilisateur = userRepository.findById(dto.userId())
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
        Seance seance = seanceRepository.findById(dto.seanceId())
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
        Reservation reservation = mapper.toEntity(dto, utilisateur, seance);
        return mapper.toDto(reservationRepository.save(reservation));
    }

}
