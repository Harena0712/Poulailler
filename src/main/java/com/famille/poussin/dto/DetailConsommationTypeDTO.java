package com.famille.poussin.dto;

import java.math.BigDecimal;

public class DetailConsommationTypeDTO {
    private Integer idTypeNourriture;
    private String nomTypeNourriture;
    private BigDecimal quantiteTotale;
    private String unite;
    private BigDecimal prixKgActuel;
    private BigDecimal coutTotal;

    public DetailConsommationTypeDTO(Integer idTypeNourriture, String nomTypeNourriture, BigDecimal quantiteTotale, String unite, BigDecimal prixKgActuel, BigDecimal coutTotal) {
        this.idTypeNourriture = idTypeNourriture;
        this.nomTypeNourriture = nomTypeNourriture;
        this.quantiteTotale = quantiteTotale;
        this.unite = unite;
        this.prixKgActuel = prixKgActuel;
        this.coutTotal = coutTotal;
    }

    public Integer getIdTypeNourriture() { return idTypeNourriture; }
    public String getNomTypeNourriture() { return nomTypeNourriture; }
    public BigDecimal getQuantiteTotale() { return quantiteTotale; }
    public BigDecimal getPrixKgActuel() { return prixKgActuel; }
    public BigDecimal getCoutTotal() { return coutTotal; }

    public String getUnite() {
        return unite;
    }
}