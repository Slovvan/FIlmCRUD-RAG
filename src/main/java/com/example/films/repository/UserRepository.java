package com.example.films.repository;


import com.example.films.model.Film;
import com.example.films.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByNomContainingIgnoreCase(String nom);
    List<User> findByEmail(String email);
}
