package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.VaccinTraitement;
import com.famille.poussin.repository.VaccinTraitementRepository;

@Service
public class VaccinTraitementService {

    @Autowired
    private VaccinTraitementRepository repo;

    public void save(VaccinTraitement VaccinTraitement) {
        repo.save(VaccinTraitement);
    }

    public List<VaccinTraitement> getAll() {
        return repo.findAll();
    }

    public VaccinTraitement getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("VaccinTraitement introuvable pour l'id: " + id));
    }

    public void delete(VaccinTraitement VaccinTraitement) {
        repo.delete(VaccinTraitement);
    }
}
