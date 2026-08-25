package com.famille.poussin.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HistoriquePrixDTO {
    private final String nomTypeNourriture;
    private final String unite;
    private final LocalDateTime dateEffet;
    private final BigDecimal prixkg;
    private final BigDecimal variation;
    private final boolean prixInitial;

    public HistoriquePrixDTO(String nomTypeNourriture, String unite, LocalDateTime dateEffet, BigDecimal prixkg,
            BigDecimal variation, boolean prixInitial) {
        this.nomTypeNourriture = nomTypeNourriture;
        this.unite = unite;
        this.dateEffet = dateEffet;
        this.prixkg = prixkg;
        this.variation = variation;
        this.prixInitial = prixInitial;
    }

    public String getNomTypeNourriture() { return nomTypeNourriture; }
    public String getUnite() { return unite; }
    public LocalDateTime getDateEffet() { return dateEffet; }
    public BigDecimal getPrixkg() { return prixkg; }
    public BigDecimal getVariation() { return variation; }
    public boolean isPrixInitial() { return prixInitial; }
}
