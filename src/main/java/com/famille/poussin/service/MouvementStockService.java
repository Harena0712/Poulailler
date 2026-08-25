package com.famille.poussin.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.*;
import com.famille.poussin.repository.MouvementStockRepository;
import com.famille.poussin.repository.VenteRepository;

@Service
public class MouvementStockService {

    @Autowired
    private MouvementStockRepository repo;

    @Autowired
    private TypeNourritureService typeNourritureService;
    
    @Autowired
    private LotService lotService;
    
    @Autowired
    private VenteRepository venteRepository;
    
    @Autowired
    private VaccinTraitementService vaccinTraitementService;

    public void save(MouvementStock MouvementStock) {
        repo.save(MouvementStock);
    }

    public List<MouvementStock> getAll() {
        return repo.findAll();
    }

    public MouvementStock getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("MouvementStock introuvable pour l'id: " + id));
    }

    public void delete(MouvementStock MouvementStock) {
        repo.delete(MouvementStock);
    }

    /**
     * Calcule la quantité restante pour chaque type de nourriture après application
     * de tous les mouvements. Retourne une map {idTypeNourriture -> quantite}.
     * Les types sans mouvement retournent 0.
     */
    public Map<Integer, BigDecimal> getRemainingQuantitiesByType() {
        Map<Integer, BigDecimal> result = new HashMap<>();

        // Initialize with all types set to zero
        List<TypeNourriture> types = typeNourritureService.getAll();
        for (TypeNourriture t : types) {
            result.put(t.getId(), BigDecimal.ZERO);
        }

        List<MouvementStock> mouvements = repo.findAll();
        for (MouvementStock m : mouvements) {
            if (m.getTypeNourriture() == null) continue;
            Integer typeId = m.getTypeNourriture().getId();
            BigDecimal q = m.getQuantite();
            if (q == null) continue;

            BigDecimal current = result.getOrDefault(typeId, BigDecimal.ZERO);

            String libelle = null;
            if (m.getTypeMouvementStock() != null) {
                libelle = m.getTypeMouvementStock().getLibelle();
            }

            boolean isEntry = false;
            if (libelle != null) {
                String low = libelle.toLowerCase();
                if (low.contains("achat") || low.contains("entrée") || low.contains("entree") || low.contains("reapprovisionnement") || low.contains("réapprovisionnement")) {
                    isEntry = true;
                }
            }

            if (isEntry) {
                current = current.add(q);
            } else {
                current = current.subtract(q);
            }

            result.put(typeId, current);
        }

        // Ensure no nulls: set to zero if null
        for (Map.Entry<Integer, BigDecimal> e : new HashMap<>(result).entrySet()) {
            if (e.getValue() == null) {
                result.put(e.getKey(), BigDecimal.ZERO);
            }
        }

        return result;
    }

    public double depenseTotalNourriture() {
        double total = 0.0;
        List<MouvementStock> list = getAll();
        for (MouvementStock m : list) {
            if (m.getPrixAchat() != null) total += m.getPrixAchat().doubleValue();
        }

        return total;
    }

    public double argentDepenserPoussin() {
        int nb = 0;
        try {
            nb = lotService.nbPoussinReste();
        } catch (Exception e) {
            nb = 0;
        }

        if (nb <= 0) return 0.0;

        double revenue = 0.0;

        List<Vente> ventes = venteRepository.findAll();
        for (Vente vente : ventes) {
            revenue += vente.getQuantiteVendue() * vente.getPrixTotal().doubleValue();
        }

        double depenseNourriture = depenseTotalNourriture();
        double depenseAchatLot = lotService.prixAchatToutLot();
        double depenseVaccin = vaccinTraitementService.depenseTotalVaccin();

        double depense = depenseNourriture + depenseAchatLot + depenseVaccin;

        double resteCourvir = depense - revenue;

        double depenseParPoussin = resteCourvir / (double) nb;
        System.out.println("SDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDSSSSSSSSSSSSSSSSSSSSS  " +resteCourvir);
        System.out.println("SDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDSSSSSSSSSSSSSSSSSSSSS  " +nb);
        return depenseParPoussin;
    }

}
