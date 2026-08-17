package com.famille.poussin.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "prixNourriture")
public class PrixNourriture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTypeNourriture")
    private TypeNourriture typeNourriture;

    @Column(name = "prixkg")
    private BigDecimal prixkg;

    @Column(name = "dateEffet")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateEffet;

    public PrixNourriture() {}

    public PrixNourriture(TypeNourriture typeNourriture, BigDecimal prixkg, LocalDateTime dateEffet) {
        this.typeNourriture = typeNourriture;
        this.prixkg = prixkg;
        this.dateEffet = dateEffet;
    }

    public PrixNourriture(int id, TypeNourriture typeNourriture, BigDecimal prixkg, LocalDateTime dateEffet) {
        this.id = id;
        this.typeNourriture = typeNourriture;
        this.prixkg = prixkg;
        this.dateEffet = dateEffet;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public TypeNourriture getTypeNourriture() { return typeNourriture; }
    public void setTypeNourriture(TypeNourriture typeNourriture) { this.typeNourriture = typeNourriture; }

    public BigDecimal getPrixkg() { return prixkg; }
    public void setPrixkg(BigDecimal prixkg) { this.prixkg = prixkg; }

    public LocalDateTime getDateEffet() { return dateEffet; }
    public void setDateEffet(LocalDateTime dateEffet) { this.dateEffet = dateEffet; }
}
