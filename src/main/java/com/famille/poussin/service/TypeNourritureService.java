package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.CategorieNourriture;
import com.famille.poussin.model.TypeNourriture;
import com.famille.poussin.repository.TypeNourritureRepository;

@Service
public class TypeNourritureService {

    @Autowired
    private TypeNourritureRepository repo;

    @Autowired
    private CategorieNourritureService categorieNourritureService;

    public void save(TypeNourriture TypeNourriture) {
        repo.save(TypeNourriture);
    }

    public List<TypeNourriture> getAll() {
        return repo.findAll();
    }

    public TypeNourriture getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("TypeNourriture introuvable pour l'id: " + id));
    }

    public void delete(TypeNourriture TypeNourriture) {
        repo.delete(TypeNourriture);
    }

}
