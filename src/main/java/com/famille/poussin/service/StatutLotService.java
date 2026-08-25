package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.StatutLot;
import com.famille.poussin.repository.StatutLotRepository;

@Service
public class StatutLotService {

    @Autowired
    private StatutLotRepository repo;

    public List<StatutLot> getAll() {
        return repo.findAll();
    }

    public StatutLot getByLibelle(String libelle) {
        return repo.findByLibelle(libelle)
                .orElseThrow(() -> new RuntimeException("StatutLot introuvable : " + libelle));
    }

    public StatutLot getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("StatutLot introuvable pour l'id: " + id));
    }

    public void save(StatutLot statutLot) {
        repo.save(statutLot);
    }

    public void delete(StatutLot statutLot) {
        repo.delete(statutLot);
    }
}
