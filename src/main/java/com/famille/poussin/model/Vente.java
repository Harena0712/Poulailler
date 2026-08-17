package com.famille.poussin.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "vente")
public class Vente {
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

    @Column(name = "quantiteVendue")
    private int quantiteVendue;

    @Column(name = "poidsTotal")
    private BigDecimal poidsTotal;

    @Column(name = "prixTotal")
    private BigDecimal prixTotal;

    @Column(name = "acheteur")
    private String acheteur;

    public Vente() {}

    public Vente(Lot lot, LocalDateTime date, int quantiteVendue, BigDecimal poidsTotal, BigDecimal prixTotal, String acheteur) {
        this.lot = lot;
        this.date = date;
        this.quantiteVendue = quantiteVendue;
        this.poidsTotal = poidsTotal;
        this.prixTotal = prixTotal;
        this.acheteur = acheteur;
    }

    public Vente(int id, Lot lot, LocalDateTime date, int quantiteVendue, BigDecimal poidsTotal, BigDecimal prixTotal, String acheteur) {
        this.id = id;
        this.lot = lot;
        this.date = date;
        this.quantiteVendue = quantiteVendue;
        this.poidsTotal = poidsTotal;
        this.prixTotal = prixTotal;
        this.acheteur = acheteur;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public int getQuantiteVendue() { return quantiteVendue; }
    public void setQuantiteVendue(int quantiteVendue) { this.quantiteVendue = quantiteVendue; }

    public BigDecimal getPoidsTotal() { return poidsTotal; }
    public void setPoidsTotal(BigDecimal poidsTotal) { this.poidsTotal = poidsTotal; }

    public BigDecimal getPrixTotal() { return prixTotal; }
    public void setPrixTotal(BigDecimal prixTotal) { this.prixTotal = prixTotal; }

    public String getAcheteur() { return acheteur; }
    public void setAcheteur(String acheteur) { this.acheteur = acheteur; }
}
