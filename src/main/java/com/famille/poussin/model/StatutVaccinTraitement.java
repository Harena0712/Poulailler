package com.famille.poussin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "statutVaccinTraitement")
public class StatutVaccinTraitement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "libelle")
    private String libelle;

    public StatutVaccinTraitement() {}

    public StatutVaccinTraitement(String libelle) { this.libelle = libelle; }

    public StatutVaccinTraitement(int id, String libelle) { this.id = id; this.libelle = libelle; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
}
