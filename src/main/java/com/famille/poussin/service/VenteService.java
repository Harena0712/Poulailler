package com.famille.poussin.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.*;
import com.famille.poussin.repository.VenteRepository;

@Service
public class VenteService {

    @Autowired
    private VenteRepository repo;

    @Autowired
    private LotService lotService;

    @Autowired
    private StatutLotService statutLotService;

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

    public List<Vente> getAllByIdLot(Lot lot) {
        return repo.findByLot(lot);
    }

    public int totalVendue() {
        List<Vente> ventes = getAll();

        int nbVendu = 0;

        for (Vente vente : ventes) {
            nbVendu += vente.getQuantiteVendue();
        }

        return nbVendu;
    }

    public double totalRevenu() {
        List<Vente> ventes = getAll();

        double totalRevenue = 0;

        for (Vente vente : ventes) {
            double montantVente = vente.getPrixTotal().doubleValue() * vente.getQuantiteVendue();
            totalRevenue += montantVente;
        }

        return totalRevenue;
    }

    public void updateInfoLot() {
        List<Lot> lots = lotService.getAll();

        for (Lot lot : lots) {
            int qntVendu = 0;
            List<Vente> ventes = getAllByIdLot(lot);
            for (Vente vente : ventes) {
                qntVendu += vente.getQuantiteVendue();
            }
            int effectifActuelle = lot.getEffectifInitial() - qntVendu;
            lot.setEffectifActuel(effectifActuelle);

            if (effectifActuelle == 0) {
                lot.setStatutLot(statutLotService.getByLibelle("Cloture"));
            }

            lotService.save(lot);
        }
    }
}
