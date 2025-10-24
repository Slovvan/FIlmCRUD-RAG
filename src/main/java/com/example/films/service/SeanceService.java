package com.example.films.service;

import com.example.films.DTO.FilmDto;
import com.example.films.DTO.FilmDtoMapper;
import com.example.films.DTO.SeanceDto;
import com.example.films.DTO.SeanceDtoMapper;
import com.example.films.model.Film;
import com.example.films.model.Salle;
import com.example.films.model.Seance;
import com.example.films.repository.FilmRepository;
import com.example.films.repository.SalleRepository;
import com.example.films.repository.SeanceRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeanceService {
    private final SeanceRepository seanceRepository;
    private final SeanceDtoMapper mapper;
    private final FilmRepository filmRepository;
    private final SalleRepository salleRepository;

    public SeanceService(SeanceRepository seanceRepository, SeanceDtoMapper mapper, FilmRepository filmRepository, SalleRepository salleRepository) {
        this.seanceRepository = seanceRepository;
        this.filmRepository = filmRepository;
        this.salleRepository = salleRepository;
        this.mapper = mapper;
    }

    public List<SeanceDto> getAllSeances() {
        return seanceRepository.findAll().stream().map(mapper::toDto)
                .toList();
    }

    public SeanceDto getSeanceById(Long id) throws ChangeSetPersister.NotFoundException {
        return seanceRepository.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
    }

    public SeanceDto createSeance(SeanceDto dto) throws ChangeSetPersister.NotFoundException {
        Film film = filmRepository.findById(dto.filmId())
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
        Salle salle = salleRepository.findById(dto.salleId())
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
        Seance seance = mapper.toEntity(dto, salle, film);
        return mapper.toDto(seanceRepository.save(seance));
    }
}

