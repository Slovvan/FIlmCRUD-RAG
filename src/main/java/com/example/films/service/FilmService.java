package com.example.films.service;

import com.example.films.DTO.FilmDto;
import com.example.films.DTO.FilmDtoMapper;
import com.example.films.exception.AccessDeniedException;
import com.example.films.exception.ResourceNotFoundException;
import com.example.films.model.Film;
import com.example.films.model.Role;
import com.example.films.model.User;
import com.example.films.repository.FilmRepository;
import com.example.films.repository.UserRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {
    private final FilmRepository filmRepository;
    private final FilmDtoMapper mapper;
    private final UserRepository userRepository;

    public FilmService(FilmRepository filmRepository, FilmDtoMapper mapper, UserRepository userRepository) {
        this.filmRepository = filmRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }
    public List<FilmDto> getAllFilms() {
        return filmRepository.findAll().stream().map(mapper::toDto)
                .toList();
    }
    public FilmDto getFilmById(Long id) throws ChangeSetPersister.NotFoundException {
        return filmRepository.findById(id).map(mapper::toDto)
                .orElseThrow(()-> new ChangeSetPersister.NotFoundException());
    }
    public FilmDto createFilm(FilmDto dto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur avec id " + userId + " non trouvé"));
        if (user.getRole() == Role.USER ) {
            throw new AccessDeniedException("Seulement Les producteurs/distributeurs peuvent ajouter de nouveaux films.");
        }
        Film film = mapper.toEntity(dto);
        return mapper.toDto(filmRepository.save(film));
    }
}
