package com.famille.poussin.dto;

public class ParametreDTO {
    private final int id;
    private final String libelle;

    public ParametreDTO(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId() { return id; }
    public String getLibelle() { return libelle; }
}
