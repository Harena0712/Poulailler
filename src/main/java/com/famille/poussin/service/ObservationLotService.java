package com.famille.poussin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Lot;
import com.famille.poussin.model.ObservationLot;
import com.famille.poussin.repository.ObservationLotRepository;

@Service
public class ObservationLotService {

    @Autowired
    private ObservationLotRepository repo;

    public void save(ObservationLot Observationlot) {
        repo.save(Observationlot);
    }

    public List<ObservationLot> getAll() {
        return repo.findAll();
    }

    public ObservationLot getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Observation du lot introuvable : " + id));
    }

    public void delete(ObservationLot Observationlot) {
        repo.delete(Observationlot);
    }

    public List<ObservationLot> getAllByIdLot(Lot lot) {
        return repo.findAllByLot(lot)
                .orElseThrow(() -> new RuntimeException("Observation du lot n°" + lot.getId() + " introuvable"));
    }

}
