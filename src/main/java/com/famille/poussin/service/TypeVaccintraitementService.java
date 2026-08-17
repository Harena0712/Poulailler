package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.TypeVaccintraitement;
import com.famille.poussin.repository.TypeVaccintraitementRepository;

@Service
public class TypeVaccintraitementService {

    @Autowired
    private TypeVaccintraitementRepository repo;

    public void save(TypeVaccintraitement TypeVaccintraitement) {
        repo.save(TypeVaccintraitement);
    }

    public List<TypeVaccintraitement> getAll() {
        return repo.findAll();
    }

    public TypeVaccintraitement getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("TypeVaccintraitement introuvable pour l'id: " + id));
    }

    public void delete(TypeVaccintraitement TypeVaccintraitement) {
        repo.delete(TypeVaccintraitement);
    }
}
