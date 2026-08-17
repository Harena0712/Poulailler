package com.famille.poussin.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "vaccinTraitement")
public class VaccinTraitement {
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
    @JoinColumn(name = "idTypeVaccinTraitement")
    private TypeVaccintraitement typeVaccintraitement;

    @Column(name = "produit")
    private String produit;

    @Column(name = "cout")
    private BigDecimal cout;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idStatut")
    private StatutVaccinTraitement statut;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    public VaccinTraitement() {}

    public VaccinTraitement(Lot lot, LocalDateTime date, TypeVaccintraitement typeVaccintraitement, String produit, BigDecimal cout, StatutVaccinTraitement statut, String notes) {
        this.lot = lot;
        this.date = date;
        this.typeVaccintraitement = typeVaccintraitement;
        this.produit = produit;
        this.cout = cout;
        this.statut = statut;
        this.notes = notes;
    }

    public VaccinTraitement(int id, Lot lot, LocalDateTime date, TypeVaccintraitement typeVaccintraitement, String produit, BigDecimal cout, StatutVaccinTraitement statut, String notes) {
        this.id = id;
        this.lot = lot;
        this.date = date;
        this.typeVaccintraitement = typeVaccintraitement;
        this.produit = produit;
        this.cout = cout;
        this.statut = statut;
        this.notes = notes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Lot getLot() { return lot; }
    public void setLot(Lot lot) { this.lot = lot; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public TypeVaccintraitement getTypeVaccintraitement() { return typeVaccintraitement; }
    public void setTypeVaccintraitement(TypeVaccintraitement typeVaccintraitement) { this.typeVaccintraitement = typeVaccintraitement; }

    public String getProduit() { return produit; }
    public void setProduit(String produit) { this.produit = produit; }

    public BigDecimal getCout() { return cout; }
    public void setCout(BigDecimal cout) { this.cout = cout; }

    public StatutVaccinTraitement getStatut() { return statut; }
    public void setStatut(StatutVaccinTraitement statut) { this.statut = statut; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
