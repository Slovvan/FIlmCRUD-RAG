package com.example.films;

import com.example.films.DTO.FilmDto;
import com.example.films.controller.FilmController;
import com.example.films.service.FilmService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FilmController.class)
class FilmControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FilmService filmService;

    @Test
    void testGetAllFilms() throws Exception {
        FilmDto filmDto = new FilmDto(1L, "Inception", "Sci-Fi", 148, LocalDate.of(2010, 7, 16), 10.0);

        when(filmService.getAllFilms()).thenReturn(List.of(filmDto));

        mockMvc.perform(get("/films"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titre").value("Inception"))
                .andExpect(jsonPath("$[0].genre").value("Sci-Fi"));
    }
}
