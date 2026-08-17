package com.famille.poussin.model;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "stockNourriture")
public class StockNourriture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTypeNourriture")
    private TypeNourriture typeNourriture;

    @Column(name = "quantiteActuelle")
    private BigDecimal quantiteActuelle;

    public StockNourriture() {}

    public StockNourriture(TypeNourriture typeNourriture, BigDecimal quantiteActuelle) {
        this.typeNourriture = typeNourriture;
        this.quantiteActuelle = quantiteActuelle;
    }

    public StockNourriture(int id, TypeNourriture typeNourriture, BigDecimal quantiteActuelle) {
        this.id = id;
        this.typeNourriture = typeNourriture;
        this.quantiteActuelle = quantiteActuelle;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public TypeNourriture getTypeNourriture() { return typeNourriture; }
    public void setTypeNourriture(TypeNourriture typeNourriture) { this.typeNourriture = typeNourriture; }

    public BigDecimal getQuantiteActuelle() { return quantiteActuelle; }
    public void setQuantiteActuelle(BigDecimal quantiteActuelle) { this.quantiteActuelle = quantiteActuelle; }
}
