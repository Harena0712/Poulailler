package com.famille.poussin.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.*;
import com.famille.poussin.repository.PrixNourritureRepository;

@Service
public class PrixNourritureService {

    @Autowired
    private PrixNourritureRepository repo;

    public void save(PrixNourriture PrixNourriture) {
        repo.save(PrixNourriture);
    }

    public List<PrixNourriture> getAll() {
        return repo.findAll();
    }

    public PrixNourriture getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("PrixNourriture introuvable pour l'id: " + id));
    }

    public void delete(PrixNourriture PrixNourriture) {
        repo.delete(PrixNourriture);
    }

    public BigDecimal getPrixActuel(TypeNourriture typeNourriture) {
        return repo.findTopByTypeNourritureOrderByDateEffetDesc(typeNourriture)
                .map(PrixNourriture::getPrixkg)
                .orElse(BigDecimal.ZERO);
    }
}