package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.CategorieNourriture;
import com.famille.poussin.repository.CategorieNourritureRepository;

@Service
public class CategorieNourritureService {

    @Autowired
    private CategorieNourritureRepository repo;

    public void save(CategorieNourriture CategorieNourriture) {
        repo.save(CategorieNourriture);
    }

    public List<CategorieNourriture> getAll() {
        return repo.findAll();
    }

    public CategorieNourriture getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("CategorieNourriture introuvable pour l'id: " + id));
    }

    public void delete(CategorieNourriture CategorieNourriture) {
        repo.delete(CategorieNourriture);
    }
}
