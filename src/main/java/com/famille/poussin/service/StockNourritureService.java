package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.StockNourriture;
import com.famille.poussin.repository.StockNourritureRepository;

@Service
public class StockNourritureService {

    @Autowired
    private StockNourritureRepository repo;

    public void save(StockNourriture StockNourriture) {
        repo.save(StockNourriture);
    }

    public List<StockNourriture> getAll() {
        return repo.findAll();
    }

    public StockNourriture getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("StockNourriture introuvable pour l'id: " + id));
    }

    public void delete(StockNourriture StockNourriture) {
        repo.delete(StockNourriture);
    }

}
