package com.famille.poussin.service;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.dto.*;
import com.famille.poussin.model.*;
import com.famille.poussin.repository.ConsommationJournaliereRepository;

@Service
public class ConsommationJournaliereService {

    @Autowired
    private ConsommationJournaliereRepository repo;

    @Autowired
    private PrixNourritureService prixNourritureService;

    @Autowired
    private TypeNourritureService typeNourritureService;

    public void save(ConsommationJournaliere ConsommationJournaliere) {
        repo.save(ConsommationJournaliere);
    }

    public List<ConsommationJournaliere> getAll() {
        return repo.findAll();
    }

    public ConsommationJournaliere getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("ConsommationJournaliere introuvable pour l'id: " + id));
    }

    public void delete(ConsommationJournaliere ConsommationJournaliere) {
        repo.delete(ConsommationJournaliere);
    }

    public List<ResumeConsommationDTO> resumeParLot() {
        List<ConsommationJournaliere> consommations = repo.findAll();

        // // Récupérer tous les types de nourriture uniques
        // Set<TypeNourriture> tousLesTypes = consommations.stream()
        //         .map(ConsommationJournaliere::getTypeNourriture)
        //         .collect(Collectors.toSet());
        List<TypeNourriture> tousLesTypes = typeNourritureService.getAll();

        // Regrouper toutes les consommations par lot
        Map<Lot, List<ConsommationJournaliere>> parLot = consommations.stream()
                .collect(Collectors.groupingBy(ConsommationJournaliere::getLot));

        List<ResumeConsommationDTO> resultats = new ArrayList<>();

        for (Map.Entry<Lot, List<ConsommationJournaliere>> entreeLot : parLot.entrySet()) {
            Lot lot = entreeLot.getKey();
            List<ConsommationJournaliere> consosDuLot = entreeLot.getValue();

            // Pour ce lot, regrouper les quantités par type de nourriture
            Map<TypeNourriture, BigDecimal> quantiteParType = consosDuLot.stream()
                    .collect(Collectors.groupingBy(
                            ConsommationJournaliere::getTypeNourriture,
                            Collectors.reducing(BigDecimal.ZERO, ConsommationJournaliere::getQuantite,
                                    BigDecimal::add)));

            List<DetailConsommationTypeDTO> details = new ArrayList<>();
            BigDecimal coutTotalLot = BigDecimal.ZERO;

            // Parcourir tous les types de nourriture pour combler les vides
            for (TypeNourriture type : tousLesTypes) {
                BigDecimal quantiteTotale = quantiteParType.getOrDefault(type, BigDecimal.ZERO);
                String unite = type.getUnite().getLibelle();

                System.out.println(type.getUnite());
                System.out.println(unite);
                System.out.println(unite);
                System.out.println(unite);
                BigDecimal prixKg = prixNourritureService.getPrixActuel(type);
                BigDecimal coutType = quantiteTotale.multiply(prixKg);

                details.add(new DetailConsommationTypeDTO(
                        type.getId(), type.getNom(), quantiteTotale, unite, prixKg, coutType));

                coutTotalLot = coutTotalLot.add(coutType);
            }

            resultats.add(new ResumeConsommationDTO(lot.getId(), lot.getNom(), details, coutTotalLot));
        }

        return resultats;
    }

    public List<ConsommationJournaliere> getConsommationsDuJour() {
        LocalDateTime debutJournee = LocalDate.now().atStartOfDay();
        LocalDateTime finJournee = LocalDate.now().atTime(LocalTime.MAX);

        return repo.findByDateBetween(debutJournee, finJournee);
    }
}