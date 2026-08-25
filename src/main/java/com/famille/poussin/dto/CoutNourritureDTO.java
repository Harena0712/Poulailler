package com.famille.poussin.dto;

import java.math.BigDecimal;

public class CoutNourritureDTO {
    private String type;
    private BigDecimal quantite; // in kg or unit
    private BigDecimal cout; // amount in currency
    private double part; // percentage (0-100)

    public CoutNourritureDTO() {}

    public CoutNourritureDTO(String type, BigDecimal quantite, BigDecimal cout, double part) {
        this.type = type;
        this.quantite = quantite;
        this.cout = cout;
        this.part = part;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public BigDecimal getQuantite() { return quantite; }
    public void setQuantite(BigDecimal quantite) { this.quantite = quantite; }

    public BigDecimal getCout() { return cout; }
    public void setCout(BigDecimal cout) { this.cout = cout; }

    public double getPart() { return part; }
    public void setPart(double part) { this.part = part; }
}
