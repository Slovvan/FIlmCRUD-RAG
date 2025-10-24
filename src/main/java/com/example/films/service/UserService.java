package com.example.films.service;

import com.example.films.DTO.FilmDto;
import com.example.films.DTO.FilmDtoMapper;
import com.example.films.DTO.UserDto;
import com.example.films.DTO.UserDtoMapper;
import com.example.films.model.Film;
import com.example.films.model.User;
import com.example.films.repository.FilmRepository;
import com.example.films.repository.UserRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserDtoMapper mapper;

    public UserService(UserRepository userRepository, UserDtoMapper mapper) {
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream().map(mapper::toDto)
                .toList();
    }

    public UserDto getUserById(Long id) throws ChangeSetPersister.NotFoundException {
        return userRepository.findById(id).map(mapper::toDto)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());
    }

    public UserDto createUser(UserDto dto) {
        User user = mapper.toEntity(dto);
        return mapper.toDto(userRepository.save(user));
    }
}

