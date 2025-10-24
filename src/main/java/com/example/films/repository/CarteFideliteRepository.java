package com.example.films.repository;


import com.example.films.model.CarteFidelite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarteFideliteRepository extends JpaRepository<CarteFidelite, Long> {
}
