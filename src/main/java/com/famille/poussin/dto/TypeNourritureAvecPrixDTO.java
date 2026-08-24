package com.famille.poussin.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.famille.poussin.model.TypeNourriture;

public class TypeNourritureAvecPrixDTO {
    private TypeNourriture type;
    private BigDecimal prixActuel;
    private LocalDateTime dateEffet;

    public TypeNourritureAvecPrixDTO(TypeNourriture type, BigDecimal prixActuel, LocalDateTime dateEffet) {
        this.type = type;
        this.prixActuel = prixActuel;
        this.dateEffet = dateEffet;
    }

    public TypeNourriture getType() { return type; }
    public BigDecimal getPrixActuel() { return prixActuel; }
    public LocalDateTime getDateEffet() { return dateEffet; }
}