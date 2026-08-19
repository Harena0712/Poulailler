package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Unite;
import com.famille.poussin.repository.UniteRepository;

@Service
public class UniteService {

    @Autowired
    private UniteRepository repo;

    public void save(Unite unite) {
        repo.save(unite);
    }

    public List<Unite> getAll() {
        return repo.findAll();
    }

    public Unite getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Unite introuvable pour l'id: " + id));
    }

    public void delete(Unite unite) {
        repo.delete(unite);
    }
}
