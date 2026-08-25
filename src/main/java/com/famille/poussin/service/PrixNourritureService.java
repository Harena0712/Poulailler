package com.famille.poussin.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.famille.poussin.dto.TypeNourritureAvecPrixDTO;
import com.famille.poussin.dto.HistoriquePrixDTO;
import com.famille.poussin.model.*;
import com.famille.poussin.repository.PrixNourritureRepository;

@Service
public class PrixNourritureService {

    @Autowired
    private PrixNourritureRepository repo;

    @Autowired
    private TypeNourritureService typeNourritureService;

    public void save(PrixNourriture PrixNourriture) {
        repo.save(PrixNourriture);
    }

    public List<PrixNourriture> getAll() {
        return repo.findAll();
    }

    public PrixNourriture getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("PrixNourriture introuvable pour l'id: " + id));
    }

    public void delete(PrixNourriture PrixNourriture) {
        repo.delete(PrixNourriture);
    }

    public void deleteByTypeNourriture(TypeNourriture typeNourriture) {
        List<PrixNourriture> prix = repo.findAll().stream()
                .filter(p -> p.getTypeNourriture() != null && p.getTypeNourriture().getId() == typeNourriture.getId())
                .collect(Collectors.toList());
        for (PrixNourriture p : prix) {
            repo.delete(p);
        }
    }

    public BigDecimal getPrixActuel(TypeNourriture typeNourriture) {
        return getPrixApplicable(typeNourriture, LocalDateTime.now());
    }

    /**
     * Retourne le dernier prix entré en vigueur à la date indiquée. Un prix
     * programmé après cette date ne doit jamais modifier le coût du passé.
     */
    public BigDecimal getPrixApplicable(TypeNourriture typeNourriture, LocalDateTime date) {
        if (typeNourriture == null || date == null) {
            return BigDecimal.ZERO;
        }

        return repo.findTopByTypeNourritureAndDateEffetLessThanEqualOrderByDateEffetDescIdDesc(typeNourriture, date)
                .map(PrixNourriture::getPrixkg)
                .orElse(BigDecimal.ZERO);
    }

    public PrixNourriture getPrixActuelEntity(TypeNourriture typeNourriture) {
        return repo.findTopByTypeNourritureAndDateEffetLessThanEqualOrderByDateEffetDescIdDesc(typeNourriture,
                LocalDateTime.now())
                .orElse(null);
    }

    public List<PrixNourriture> getPrixActuelsTousTypes() {
        return typeNourritureService.getAll().stream()
                .map(this::getPrixActuelEntity)
                .filter(prix -> prix != null)
                .collect(Collectors.toList());
    }

    public List<TypeNourritureAvecPrixDTO> listerAvecPrixActuel() {
        List<TypeNourriture> tousLesTypes = typeNourritureService.getAll();
        List<PrixNourriture> prixActuels = getPrixActuelsTousTypes();

        // Index rapide : idTypeNourriture -> son prix le plus récent
        Map<Integer, PrixNourriture> prixParType = prixActuels.stream()
                .collect(Collectors.toMap(p -> p.getTypeNourriture().getId(), p -> p));

        List<TypeNourritureAvecPrixDTO> resultats = new ArrayList<>();

        for (TypeNourriture type : tousLesTypes) {
            PrixNourriture prix = prixParType.get(type.getId());

            if (prix != null) {
                resultats.add(new TypeNourritureAvecPrixDTO(type, prix.getPrixkg(), prix.getDateEffet()));
            } else {
                resultats.add(new TypeNourritureAvecPrixDTO(type, null, null)); // aucun prix saisi pour ce type
            }
        }

        return resultats;
    }

    /**
     * Construit l'historique de tous les types de nourriture. La variation est
     * comparée au prix précédent du même type, jamais à celui d'un autre type.
     */
    @Transactional(readOnly = true)
    public List<HistoriquePrixDTO> getHistoriquePrixTousTypes() {
        Map<Integer, List<PrixNourriture>> prixParType = repo.findAllByOrderByDateEffetAscIdAsc().stream()
                .filter(prix -> prix.getTypeNourriture() != null)
                .collect(Collectors.groupingBy(prix -> prix.getTypeNourriture().getId()));

        List<HistoriquePrixDTO> historique = new ArrayList<>();
        for (List<PrixNourriture> prixDuType : prixParType.values()) {
            PrixNourriture prixPrecedent = null;
            for (PrixNourriture prix : prixDuType) {
                BigDecimal variation = calculerVariation(prixPrecedent, prix);
                TypeNourriture type = prix.getTypeNourriture();
                String unite = type.getUnite() != null ? type.getUnite().getLibelle() : "";

                historique.add(new HistoriquePrixDTO(type.getNom(), unite, prix.getDateEffet(), prix.getPrixkg(),
                        variation, prixPrecedent == null));
                prixPrecedent = prix;
            }
        }

        // Un type sans prix est tout de même affiché : cela permet de repérer
        // immédiatement les nourritures qui doivent encore être tarifées.
        for (TypeNourriture type : typeNourritureService.getAll()) {
            if (!prixParType.containsKey(type.getId())) {
                String unite = type.getUnite() != null ? type.getUnite().getLibelle() : "";
                historique.add(new HistoriquePrixDTO(type.getNom(), unite, null, null, null, false));
            }
        }

        historique.sort(Comparator.comparing(HistoriquePrixDTO::getDateEffet,
                Comparator.nullsLast(Comparator.reverseOrder())));
        return historique;
    }

    private BigDecimal calculerVariation(PrixNourriture prixPrecedent, PrixNourriture prixCourant) {
        if (prixPrecedent == null || prixPrecedent.getPrixkg() == null || prixCourant.getPrixkg() == null
                || prixPrecedent.getPrixkg().signum() == 0) {
            return null;
        }

        return prixCourant.getPrixkg().subtract(prixPrecedent.getPrixkg())
                .multiply(BigDecimal.valueOf(100))
                .divide(prixPrecedent.getPrixkg(), 2, RoundingMode.HALF_UP);
    }
}
