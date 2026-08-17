package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Mortalite;
import com.famille.poussin.repository.MortaliteRepository;

@Service
public class MortaliteService {

    @Autowired
    private MortaliteRepository repo;

    public void save(Mortalite Mortalite) {
        repo.save(Mortalite);
    }

    public List<Mortalite> getAll() {
        return repo.findAll();
    }

    public Mortalite getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Mortalite introuvable pour l'id: " + id));
    }

    public void delete(Mortalite Mortalite) {
        repo.delete(Mortalite);
    }
}
