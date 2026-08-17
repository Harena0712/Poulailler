package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.TypeMouvementStock;
import com.famille.poussin.repository.TypeMouvementStockRepository;

@Service
public class TypeMouvementStockService {

    @Autowired
    private TypeMouvementStockRepository repo;

    public void save(TypeMouvementStock TypeMouvementStock) {
        repo.save(TypeMouvementStock);
    }

    public List<TypeMouvementStock> getAll() {
        return repo.findAll();
    }

    public TypeMouvementStock getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("TypeMouvementStock introuvable pour l'id: " + id));
    }

    public void delete(TypeMouvementStock TypeMouvementStock) {
        repo.delete(TypeMouvementStock);
    }

}
