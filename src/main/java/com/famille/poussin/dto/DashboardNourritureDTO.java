package com.famille.poussin.dto;

import java.math.BigDecimal;

public record DashboardNourritureDTO(
        String type,
        BigDecimal cout,
        double part,
        String couleur,
        String dashArray,
        String dashOffset) {
}
