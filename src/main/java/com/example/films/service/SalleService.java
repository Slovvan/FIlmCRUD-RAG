package com.example.films.service;

import com.example.films.DTO.FilmDto;
import com.example.films.DTO.FilmDtoMapper;
import com.example.films.DTO.SalleDto;
import com.example.films.DTO.SalleDtoMapper;
import com.example.films.exception.AccessDeniedException;
import com.example.films.exception.ResourceNotFoundException;
import com.example.films.model.Film;
import com.example.films.model.Role;
import com.example.films.model.Salle;
import com.example.films.model.User;
import com.example.films.repository.FilmRepository;
import com.example.films.repository.SalleRepository;
import com.example.films.repository.UserRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalleService {
    private final SalleRepository salleRepository;
    private final UserRepository userRepository;
    private final SalleDtoMapper mapper;

    public SalleService(SalleRepository salleRepository, SalleDtoMapper mapper, UserRepository userRepository) {
        this.salleRepository = salleRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    public List<SalleDto> getAllSalles() {
        return salleRepository.findAll().stream().map(mapper::toDto)
                .toList();
    }

    public SalleDto getSalleById(Long id) throws ChangeSetPersister.NotFoundException {
        return salleRepository.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
    }

    public SalleDto createSalle(SalleDto dto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Not found"));

        if (user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Seulement L’administrateur peut ajouter des salles de projection");
        }
        Salle salle = mapper.toEntity(dto);
        return mapper.toDto(salleRepository.save(salle));
    }
}

