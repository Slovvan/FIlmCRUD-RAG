package com.example.films.controller;


import com.example.films.DTO.SalleDto;
import com.example.films.service.SalleService;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salles")
public class SalleController {

    private final SalleService salleService;
    public SalleController(SalleService salleService) {
        this.salleService = salleService;
    }
    @GetMapping
    public List<SalleDto> getAllSalles() {
        return salleService.getAllSalles();
    }
    @GetMapping("/{id}")
    public SalleDto getSalleById(@PathVariable Long id) throws
            ChangeSetPersister.NotFoundException {
        return salleService.getSalleById(id);
    }
    @PostMapping("/create")
    public SalleDto createSalle(@RequestBody SalleDto salleDto, @RequestParam Long userId) {
        return salleService.createSalle(salleDto, userId);
    }
}
