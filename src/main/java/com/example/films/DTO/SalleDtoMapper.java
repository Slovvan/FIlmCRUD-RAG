package com.example.films.DTO;

import com.example.films.model.Salle;
import org.springframework.stereotype.Component;

@Component
public class SalleDtoMapper {
    public SalleDto toDto(Salle salle) {
        return new SalleDto(salle.getId(), salle.getNom(), salle.getCapacité());
    }

    public Salle toEntity(SalleDto dto) {
        Salle Salle = new Salle();
        Salle.setNom(dto.nom());
        Salle.setCapacité(dto.capacité());
        return Salle;
    }
}
