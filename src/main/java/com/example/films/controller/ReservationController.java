package com.example.films.controller;

import com.example.films.DTO.ReservationDto;
import com.example.films.service.ReservationService;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<ReservationDto> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/{id}")
    public ReservationDto getReservationById(@PathVariable Long id) throws
            ChangeSetPersister.NotFoundException {
        return reservationService.getReservationById(id);
    }

    @PostMapping("/create")
    public ReservationDto createReservation(@RequestBody ReservationDto reservationDto) throws
            ChangeSetPersister.NotFoundException {
        return reservationService.createReservation(reservationDto);
    }
}
