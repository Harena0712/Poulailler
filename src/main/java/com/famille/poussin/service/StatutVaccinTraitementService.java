package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.StatutVaccinTraitement;
import com.famille.poussin.repository.StatutVaccinTraitementRepository;

@Service
public class StatutVaccinTraitementService {

    @Autowired
    private StatutVaccinTraitementRepository repo;

    public void save(StatutVaccinTraitement StatutVaccinTraitement) {
        repo.save(StatutVaccinTraitement);
    }

    public List<StatutVaccinTraitement> getAll() {
        return repo.findAll();
    }

    public StatutVaccinTraitement getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("StatutVaccinTraitement introuvable pour l'id: " + id));
    }

    public void delete(StatutVaccinTraitement StatutVaccinTraitement) {
        repo.delete(StatutVaccinTraitement);
    }
}
