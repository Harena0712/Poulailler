package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Vente;
import com.famille.poussin.repository.VenteRepository;

@Service
public class VenteService {

    @Autowired
    private VenteRepository repo;

    public void save(Vente Vente) {
        repo.save(Vente);
    }

    public List<Vente> getAll() {
        return repo.findAll();
    }

    public Vente getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vente introuvable pour l'id: " + id));
    }

    public void delete(Vente Vente) {
        repo.delete(Vente);
    }
}
