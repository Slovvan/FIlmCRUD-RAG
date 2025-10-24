package com.example.films;

import com.example.films.DTO.FilmDto;
import com.example.films.DTO.FilmDtoMapper;
import com.example.films.model.Film;
import com.example.films.repository.FilmRepository;
import com.example.films.service.FilmService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class FilmServiceTest {

    @Mock
    private FilmRepository filmRepository;

    @Mock
    private FilmDtoMapper mapper;

    @InjectMocks
    private FilmService filmService;

    public FilmServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllFilms() {
        Film film = new Film();
        film.setTitre("Inception");

        when(filmRepository.findAll()).thenReturn(List.of(film));
        when(mapper.toDto(film)).thenReturn(new FilmDto(1L, "Inception", "Sci-Fi", 148, LocalDate.of(2010, 7, 16), 10.0));

        List<FilmDto> films = filmService.getAllFilms();

        assertThat(films).hasSize(1);
        assertThat(films.get(0).titre()).isEqualTo("Inception");

        verify(filmRepository, times(1)).findAll();
    }
}
