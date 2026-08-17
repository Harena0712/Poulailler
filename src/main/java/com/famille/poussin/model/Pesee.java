package com.famille.poussin.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "pesee")
public class Pesee {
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

    @Column(name = "poidsmoyen")
    private BigDecimal poidsmoyen;

    @Column(name = "poidstotal")
    private BigDecimal poidstotal;

    @Column(name = "nombreSujetsPeses")
    private int nombreSujetsPeses;

    public Pesee() {}

    public Pesee(Lot lot, LocalDateTime date, BigDecimal poidsmoyen, BigDecimal poidstotal, int nombreSujetsPeses) {
        this.lot = lot;
        this.date = date;
        this.poidsmoyen = poidsmoyen;
        this.poidstotal = poidstotal;
        this.nombreSujetsPeses = nombreSujetsPeses;
    }

    public Pesee(int id, Lot lot, LocalDateTime date, BigDecimal poidsmoyen, BigDecimal poidstotal, int nombreSujetsPeses) {
        this.id = id;
        this.lot = lot;
        this.date = date;
        this.poidsmoyen = poidsmoyen;
        this.poidstotal = poidstotal;
        this.nombreSujetsPeses = nombreSujetsPeses;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public BigDecimal getPoidsmoyen() { return poidsmoyen; }
    public void setPoidsmoyen(BigDecimal poidsmoyen) { this.poidsmoyen = poidsmoyen; }

    public BigDecimal getPoidstotal() { return poidstotal; }
    public void setPoidstotal(BigDecimal poidstotal) { this.poidstotal = poidstotal; }

    public int getNombreSujetsPeses() { return nombreSujetsPeses; }
    public void setNombreSujetsPeses(int nombreSujetsPeses) { this.nombreSujetsPeses = nombreSujetsPeses; }
}
