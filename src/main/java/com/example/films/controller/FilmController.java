package com.example.films.controller;

import com.example.films.DTO.FilmDto;
import com.example.films.service.FilmService;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/films")
public class FilmController {

    private final FilmService filmService;
    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }
    @GetMapping
    public List<FilmDto> getAllFilms() {
        return filmService.getAllFilms();
    }
    @GetMapping("/{id}")
    public FilmDto getFilmById(@PathVariable Long id) throws
            ChangeSetPersister.NotFoundException {
        return filmService.getFilmById(id);
    }
    @PostMapping("/create")
    public FilmDto createFilm(@RequestBody FilmDto filmDto, @RequestParam Long userId) {
        return filmService.createFilm(filmDto, userId);
    }
 }