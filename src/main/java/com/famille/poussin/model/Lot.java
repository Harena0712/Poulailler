package com.famille.poussin.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lot")
public class Lot {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "dateDebut")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateDebut;

    @Column(name = "effectifInitial")
    private int effectifInitial;

    @Column(name = "effectifActuel")
    private int effectifActuel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idStatut")
    private StatutLot statutLot;

    @Column(name = "prixAchat")
    private java.math.BigDecimal prixAchat;

    @Column(name = "fournisseur")
    private String fournisseur;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "createdAt")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime updatedAt;

    // Relations
    @OneToMany(mappedBy = "lot", cascade = CascadeType.ALL)
    private List<ObservationLot> observationLots;

    @OneToMany(mappedBy = "lot", cascade = CascadeType.ALL)
    private List<ConsommationJournaliere> consommations;

    @OneToMany(mappedBy = "lot", cascade = CascadeType.ALL)
    private List<Pesee> pesees;

    @OneToMany(mappedBy = "lot", cascade = CascadeType.ALL)
    private List<Mortalite> mortalites;

    @OneToMany(mappedBy = "lot", cascade = CascadeType.ALL)
    private List<Vente> ventes;

    @OneToMany(mappedBy = "lot", cascade = CascadeType.ALL)
    private List<VaccinTraitement> vaccins;

    public Lot() {}

    public Lot(String nom, LocalDateTime dateDebut, int effectifInitial, int effectifActuel, StatutLot statutLot, java.math.BigDecimal prixAchat, String fournisseur, String notes, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.effectifInitial = effectifInitial;
        this.effectifActuel = effectifActuel;
        this.statutLot = statutLot;
        this.prixAchat = prixAchat;
        this.fournisseur = fournisseur;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Lot(int id, String nom, LocalDateTime dateDebut, int effectifInitial, int effectifActuel, StatutLot statutLot, java.math.BigDecimal prixAchat, String fournisseur, String notes, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.effectifInitial = effectifInitial;
        this.effectifActuel = effectifActuel;
        this.statutLot = statutLot;
        this.prixAchat = prixAchat;
        this.fournisseur = fournisseur;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    public LocalDateTime getDateDebut() {
        return dateDebut;
    }
    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public int getEffectifInitial() {
        return effectifInitial;
    }

    public void setEffectifInitial(int effectifInitial) {
        this.effectifInitial = effectifInitial;
    }

    public int getEffectifActuel() {
        return effectifActuel;
    }

    public void setEffectifActuel(int effectifActuel) {
        this.effectifActuel = effectifActuel;
    }

    public StatutLot getStatutLot() {
        return statutLot;
    }

    public void setStatutLot(StatutLot statutLot) {
        this.statutLot = statutLot;
    }

    public java.math.BigDecimal getPrixAchat() {
        return prixAchat;
    }

    public void setPrixAchat(java.math.BigDecimal prixAchat) {
        this.prixAchat = prixAchat;
    }

    public String getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(String fournisseur) {
        this.fournisseur = fournisseur;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<ObservationLot> getObservationLots() {
        return observationLots;
    }

    public void setObservationLots(List<ObservationLot> observationLots) {
        this.observationLots = observationLots;
    }

    public List<ConsommationJournaliere> getConsommations() {
        return consommations;
    }

    public void setConsommations(List<ConsommationJournaliere> consommations) {
        this.consommations = consommations;
    }

    public List<Pesee> getPesees() {
        return pesees;
    }

    public void setPesees(List<Pesee> pesees) {
        this.pesees = pesees;
    }

    public List<Mortalite> getMortalites() {
        return mortalites;
    }

    public void setMortalites(List<Mortalite> mortalites) {
        this.mortalites = mortalites;
    }

    public List<Vente> getVentes() {
        return ventes;
    }

    public void setVentes(List<Vente> ventes) {
        this.ventes = ventes;
    }

    public List<VaccinTraitement> getVaccins() {
        return vaccins;
    }

    public void setVaccins(List<VaccinTraitement> vaccins) {
        this.vaccins = vaccins;
    }
}
