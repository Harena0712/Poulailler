package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.*;
import com.famille.poussin.repository.MortaliteRepository;

@Service
public class MortaliteService {

    @Autowired
    private MortaliteRepository repo;

    @Autowired
    private LotService lotService;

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

    public int totalNbMort() {
        int nbMort = 0;
        List<Lot> lots = lotService.getAll();

        for (Lot lot : lots) {
            nbMort += lot.getEffectifInitial() - lot.getEffectifActuel();
        }

        return nbMort;
    }

    public double tauxMortalite() {
        int nbMort = totalNbMort();
        int nbInitial = lotService.totalNbInitial();
        
        double tauxMortalite = ((double)nbMort / (double)nbInitial) * 100;

        return tauxMortalite;
    }

    public List<Mortalite> getAllByIdLot(Lot lot) {
        return repo.findByLot(lot);
    }
    
}
