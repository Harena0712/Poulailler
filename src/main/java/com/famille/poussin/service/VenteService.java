package com.famille.poussin.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.*;
import com.famille.poussin.repository.VenteRepository;
import com.famille.poussin.dto.CoutNourritureDTO;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VenteService {

    @Autowired
    private VenteRepository repo;

    @Autowired
    private LotService lotService;

    @Autowired
    private StatutLotService statutLotService;

    @Autowired
    private MouvementStockService mouvementStockService;

    @Autowired
    private TypeNourritureService typeNourritureService;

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
        return repo.findByLotOrderByDateDesc(lot);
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
        lotService.updateNbReste();

        List<Lot> lots = lotService.getAll();
        for (Lot lot : lots) {
            if (lot.getEffectifActuel() == 0) {
                lot.setStatutLot(statutLotService.getByLibelle("Cloture"));
                lotService.save(lot);
            }
        }
    }

    /**
     * Répartition des coûts de nourriture par type (somme sur tous les lots)
     */
    public List<CoutNourritureDTO> repartitionCoutNourriture() {
        Map<Integer, BigDecimal> qtyByType = new HashMap<>();
        Map<Integer, BigDecimal> costByType = new HashMap<>();

        List<com.famille.poussin.model.TypeNourriture> types = typeNourritureService.getAll();
        for (com.famille.poussin.model.TypeNourriture t : types) {
            qtyByType.put(t.getId(), BigDecimal.ZERO);
            costByType.put(t.getId(), BigDecimal.ZERO);
        }

        List<com.famille.poussin.model.MouvementStock> mouvements = mouvementStockService.getAll();
        for (com.famille.poussin.model.MouvementStock m : mouvements) {
            if (m.getTypeNourriture() == null) continue;
            if (m.getTypeMouvementStock() == null) continue;
            String lib = m.getTypeMouvementStock().getLibelle();
            if (lib == null) continue;
            String low = lib.toLowerCase();
            boolean isEntry = low.contains("achat") || low.contains("entrée") || low.contains("entree") || low.contains("reapprovisionnement") || low.contains("réapprovisionnement");
            if (!isEntry) continue;

            Integer id = m.getTypeNourriture().getId();
            BigDecimal q = m.getQuantite() == null ? BigDecimal.ZERO : m.getQuantite();
            BigDecimal p = m.getPrixAchat() == null ? BigDecimal.ZERO : m.getPrixAchat();

            qtyByType.put(id, qtyByType.getOrDefault(id, BigDecimal.ZERO).add(q));
            costByType.put(id, costByType.getOrDefault(id, BigDecimal.ZERO).add(p));
        }

        BigDecimal totalCost = BigDecimal.ZERO;
        for (BigDecimal c : costByType.values()) totalCost = totalCost.add(c == null ? BigDecimal.ZERO : c);

        List<CoutNourritureDTO> result = new ArrayList<>();
        for (com.famille.poussin.model.TypeNourriture t : types) {
            BigDecimal q = qtyByType.getOrDefault(t.getId(), BigDecimal.ZERO);
            BigDecimal c = costByType.getOrDefault(t.getId(), BigDecimal.ZERO);
            double part = 0.0;
            if (totalCost.compareTo(BigDecimal.ZERO) > 0) {
                part = c.multiply(BigDecimal.valueOf(100)).divide(totalCost, 2, RoundingMode.HALF_UP).doubleValue();
            }
            result.add(new CoutNourritureDTO(t.getNom(), q, c, part));
        }

        return result;
    }
}
