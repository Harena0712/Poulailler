package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.CauseMortalite;
import com.famille.poussin.repository.CauseMortaliteRepository;

@Service
public class CauseMortaliteService {

    @Autowired
    private CauseMortaliteRepository repo;

    public void save(CauseMortalite CauseMortalite) {
        repo.save(CauseMortalite);
    }

    public List<CauseMortalite> getAll() {
        return repo.findAll();
    }

    public CauseMortalite getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("CauseMortalite introuvable pour l'id: " + id));
    }

    public void delete(CauseMortalite CauseMortalite) {
        repo.delete(CauseMortalite);
    }
}
