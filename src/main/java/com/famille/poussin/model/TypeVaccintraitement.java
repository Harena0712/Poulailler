package com.famille.poussin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "typeVaccintraitement")
public class TypeVaccintraitement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "libelle")
    private String libelle;

    public TypeVaccintraitement() {}

    public TypeVaccintraitement(String libelle) { this.libelle = libelle; }

    public TypeVaccintraitement(int id, String libelle) { this.id = id; this.libelle = libelle; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
}
