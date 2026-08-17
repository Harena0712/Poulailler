package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.MouvementStock;
import com.famille.poussin.repository.MouvementStockRepository;

@Service
public class MouvementStockService {

    @Autowired
    private MouvementStockRepository repo;

    public void save(MouvementStock MouvementStock) {
        repo.save(MouvementStock);
    }

    public List<MouvementStock> getAll() {
        return repo.findAll();
    }

    public MouvementStock getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("MouvementStock introuvable pour l'id: " + id));
    }

    public void delete(MouvementStock MouvementStock) {
        repo.delete(MouvementStock);
    }

}
