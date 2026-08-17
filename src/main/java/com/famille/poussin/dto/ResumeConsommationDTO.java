package com.famille.poussin.dto;

import java.math.BigDecimal;
import java.util.List;

public class ResumeConsommationDTO {
    private Integer idLot;
    private String nomLot;
    private List<DetailConsommationTypeDTO> details;
    private BigDecimal coutTotal;

    public ResumeConsommationDTO(Integer idLot, String nomLot, List<DetailConsommationTypeDTO> details, BigDecimal coutTotal) {
        this.idLot = idLot;
        this.nomLot = nomLot;
        this.details = details;
        this.coutTotal = coutTotal;
    }

    public Integer getIdLot() { return idLot; }
    public String getNomLot() { return nomLot; }
    public List<DetailConsommationTypeDTO> getDetails() { return details; }
    public BigDecimal getCoutTotal() { return coutTotal; }
}