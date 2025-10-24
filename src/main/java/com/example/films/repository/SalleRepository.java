package com.example.films.repository;


import com.example.films.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    List<Salle> findByNomContainingIgnoreCase(String nom);
    List<Salle> findByCapacité(String capacité);
}
