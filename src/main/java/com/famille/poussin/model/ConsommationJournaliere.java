package com.famille.poussin.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "consommationJournaliere")
public class ConsommationJournaliere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idLot")
    private Lot lot;

    @Column(name = "date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTypeNourriture")
    private TypeNourriture typeNourriture;

    @Column(name = "quantite")
    private BigDecimal quantite;

    public ConsommationJournaliere() {}

    public ConsommationJournaliere(Lot lot, LocalDateTime date, TypeNourriture typeNourriture, BigDecimal quantite) {
        this.lot = lot;
        this.date = date;
        this.typeNourriture = typeNourriture;
        this.quantite = quantite;
    }

    public ConsommationJournaliere(int id, Lot lot, LocalDateTime date, TypeNourriture typeNourriture, BigDecimal quantite) {
        this.id = id;
        this.lot = lot;
        this.date = date;
        this.typeNourriture = typeNourriture;
        this.quantite = quantite;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public TypeNourriture getTypeNourriture() { return typeNourriture; }
    public void setTypeNourriture(TypeNourriture typeNourriture) { this.typeNourriture = typeNourriture; }

    public BigDecimal getQuantite() { return quantite; }
    public void setQuantite(BigDecimal quantite) { this.quantite = quantite; }
}
