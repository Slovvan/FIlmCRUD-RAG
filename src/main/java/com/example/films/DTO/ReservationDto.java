package com.example.films.DTO;

import java.time.LocalDate;

public record ReservationDto(Long id, Long userId, Long seanceId, int nombrePlaces) {}

