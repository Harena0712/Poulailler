package com.famille.poussin.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.dto.TypeNourritureAvecPrixDTO;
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
        return repo.findTopByTypeNourritureOrderByDateEffetDesc(typeNourriture)
                .map(PrixNourriture::getPrixkg)
                .orElse(BigDecimal.ZERO);
    }

    public PrixNourriture getPrixActuelEntity(TypeNourriture typeNourriture) {
        return repo.findTopByTypeNourritureOrderByDateEffetDesc(typeNourriture)
                .orElse(null);
    }

    public List<PrixNourriture> getPrixActuelsTousTypes() {
        return repo.findPrixActuelsTousTypes();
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
}