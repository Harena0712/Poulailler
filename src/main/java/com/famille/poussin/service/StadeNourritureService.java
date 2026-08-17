package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.StadeNourriture;
import com.famille.poussin.repository.StadeNourritureRepository;

@Service
public class StadeNourritureService {

    @Autowired
    private StadeNourritureRepository repo;

    public void save(StadeNourriture StadeNourriture) {
        repo.save(StadeNourriture);
    }

    public List<StadeNourriture> getAll() {
        return repo.findAll();
    }

    public StadeNourriture getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("StadeNourriture introuvable pour l'id: " + id));
    }

    public void delete(StadeNourriture StadeNourriture) {
        repo.delete(StadeNourriture);
    }
}
