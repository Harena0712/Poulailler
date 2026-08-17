package com.famille.poussin.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "mouvementStock")
public class MouvementStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTypeNourriture")
    private TypeNourriture typeNourriture;

    @Column(name = "date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime date;

    @Column(name = "quantite")
    private BigDecimal quantite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTypeMouvementStock")
    private TypeMouvementStock typeMouvementStock;

    @Column(name = "prixAchat")
    private BigDecimal prixAchat;

    public MouvementStock() {}

    public MouvementStock(TypeNourriture typeNourriture, LocalDateTime date, BigDecimal quantite, TypeMouvementStock typeMouvementStock, BigDecimal prixAchat) {
        this.typeNourriture = typeNourriture;
        this.date = date;
        this.quantite = quantite;
        this.typeMouvementStock = typeMouvementStock;
        this.prixAchat = prixAchat;
    }

    public MouvementStock(int id, TypeNourriture typeNourriture, LocalDateTime date, BigDecimal quantite, TypeMouvementStock typeMouvementStock, BigDecimal prixAchat) {
        this.id = id;
        this.typeNourriture = typeNourriture;
        this.date = date;
        this.quantite = quantite;
        this.typeMouvementStock = typeMouvementStock;
        this.prixAchat = prixAchat;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public TypeNourriture getTypeNourriture() { return typeNourriture; }
    public void setTypeNourriture(TypeNourriture typeNourriture) { this.typeNourriture = typeNourriture; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public BigDecimal getQuantite() { return quantite; }
    public void setQuantite(BigDecimal quantite) { this.quantite = quantite; }

    public TypeMouvementStock getTypeMouvementStock() { return typeMouvementStock; }
    public void setTypeMouvementStock(TypeMouvementStock typeMouvementStock) { this.typeMouvementStock = typeMouvementStock; }

    public BigDecimal getPrixAchat() { return prixAchat; }
    public void setPrixAchat(BigDecimal prixAchat) { this.prixAchat = prixAchat; }
}
