package com.famille.poussin.dto;

public class ParametrePageDTO {
    private final String code;
    private final String titre;
    private final String description;

    public ParametrePageDTO(String code, String titre, String description) {
        this.code = code;
        this.titre = titre;
        this.description = description;
    }

    public String getCode() { return code; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
}
