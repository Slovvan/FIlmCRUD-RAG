package com.example.films.controller;

import com.example.films.DTO.FilmDto;
import com.example.films.DTO.SeanceDto;
import com.example.films.service.SeanceService;
import com.example.films.service.SeanceService;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seances")
public class SeanceController {

    private final SeanceService seanceService;
    public SeanceController(SeanceService seanceService) {
        this.seanceService = seanceService;
    }
    @GetMapping
    public List<SeanceDto> getAllSeances() {
        return seanceService.getAllSeances();
    }
    @GetMapping("/{id}")
    public SeanceDto getSeanceById(@PathVariable Long id) throws
            ChangeSetPersister.NotFoundException {
        return seanceService.getSeanceById(id);
    }
    @PostMapping("/create")
    public SeanceDto createSeance(@RequestBody SeanceDto seanceDto) throws
            ChangeSetPersister.NotFoundException {
        return seanceService.createSeance(seanceDto);
    }
}
