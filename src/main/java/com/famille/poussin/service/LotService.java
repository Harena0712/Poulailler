package com.famille.poussin.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Lot;
import com.famille.poussin.repository.LotRepository;

@Service
public class LotService {

    @Autowired
    private LotRepository repo;

    public void save(Lot lot) {
        repo.save(lot);
    }

    public List<Lot> getAll() {
        return repo.findAll();
    }

    public Lot getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Lot introuvable : " + id));
    }

    public void delete(Lot lot) {
        repo.delete(lot);
    }

    public double tauxSurvieLot(int id) {
        Lot lot = getById(id);
        double taux = ((double) lot.getEffectifActuel() / (double) lot.getEffectifInitial()) * 100;
        return taux;
    }

    public long ageLot(int id) {
        LocalDateTime dateDebut = getById(id).getDateDebut();
        long jours = ChronoUnit.DAYS.between(dateDebut, LocalDateTime.now());
        return jours;
    }

}
