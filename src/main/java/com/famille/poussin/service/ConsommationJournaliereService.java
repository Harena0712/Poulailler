package com.famille.poussin.service;

import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.famille.poussin.dto.*;
import com.famille.poussin.model.*;
import com.famille.poussin.repository.ConsommationJournaliereRepository;
import com.famille.poussin.repository.MouvementStockRepository;
import com.famille.poussin.repository.StockNourritureRepository;

@Service
public class ConsommationJournaliereService {

    @Autowired
    private ConsommationJournaliereRepository repo;

    @Autowired
    private PrixNourritureService prixNourritureService;

    @Autowired
    private TypeNourritureService typeNourritureService;

    @Autowired
    private LotService lotService;

    @Autowired
    private StockNourritureRepository stockNourritureRepository;

    @Autowired
    private MouvementStockRepository mouvementStockRepository;

    @Autowired
    private TypeMouvementStockService typeMouvementStockService;

    public void save(ConsommationJournaliere ConsommationJournaliere) {
        repo.save(ConsommationJournaliere);
    }

    @Transactional
    public void ajouterConsommation(ConsommationJournaliere consommationJournaliere) {
        if (consommationJournaliere == null) {
            throw new RuntimeException("Consommation journalière manquante.");
        }
        if (consommationJournaliere.getLot() == null) {
            throw new RuntimeException("Lot manquant.");
        }
        if (consommationJournaliere.getTypeNourriture() == null) {
            throw new RuntimeException("Type de nourriture manquant.");
        }

        BigDecimal quantite = normaliserQuantite(consommationJournaliere.getQuantite());
        verifierQuantitePositive(quantite);
        verifierStockSuffisant(consommationJournaliere.getTypeNourriture(), quantite);

        consommationJournaliere.setQuantite(quantite);
        repo.save(consommationJournaliere);

        creerMouvementConsommation(consommationJournaliere);
        ajusterStockConsommation(consommationJournaliere.getTypeNourriture(), quantite, false);
    }

    @Transactional
    public void modifierConsommation(int id, int lotId, LocalDateTime date, int typeNourritureId, BigDecimal quantite) {
        ConsommationJournaliere consommation = getById(id);
        MouvementStock mouvementConsommation = trouverMouvementConsommation(consommation);

        TypeNourriture ancienType = consommation.getTypeNourriture();
        BigDecimal ancienneQuantite = normaliserQuantite(consommation.getQuantite());
        TypeNourriture nouveauType = typeNourritureService.getById(typeNourritureId);
        BigDecimal nouvelleQuantite = normaliserQuantite(quantite);

        verifierQuantitePositive(nouvelleQuantite);
        verifierStockSuffisantPourModification(ancienType, ancienneQuantite, nouveauType, nouvelleQuantite);

        consommation.setLot(lotService.getById(lotId));
        consommation.setDate(date);
        consommation.setTypeNourriture(nouveauType);
        consommation.setQuantite(nouvelleQuantite);
        repo.save(consommation);

        ajusterStockConsommation(ancienType, ancienneQuantite, true);
        ajusterStockConsommation(nouveauType, nouvelleQuantite, false);

        if (mouvementConsommation == null) {
            throw new RuntimeException("Mouvement de consommation introuvable pour cette ligne.");
        }

        mouvementConsommation.setTypeNourriture(nouveauType);
        mouvementConsommation.setDate(date);
        mouvementConsommation.setQuantite(nouvelleQuantite);
        mouvementConsommation.setTypeMouvementStock(trouverTypeMouvementConsommation());
        mouvementConsommation.setPrixAchat(null);
        mouvementStockRepository.save(mouvementConsommation);
    }

    public List<ConsommationJournaliere> getAll() {
        return repo.findAll();
    }

    public ConsommationJournaliere getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("ConsommationJournaliere introuvable pour l'id: " + id));
    }

    @Transactional
    public void supprimerConsommation(int id) {
        ConsommationJournaliere consommation = getById(id);
        MouvementStock mouvementConsommation = trouverMouvementConsommation(consommation);

        // Annuler la sortie de stock provoquée par la consommation avant de
        // supprimer la ligne. Ainsi la quantité disponible redevient exacte.
        ajusterStockConsommation(consommation.getTypeNourriture(),
                normaliserQuantite(consommation.getQuantite()), true);

        repo.delete(consommation);

        // Les consommations créent un mouvement de stock correspondant. On le
        // retire également pour que l'historique des mouvements reste cohérent.
        if (mouvementConsommation != null) {
            mouvementStockRepository.delete(mouvementConsommation);
        }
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
                BigDecimal coutType = consosDuLot.stream()
                        .filter(consommation -> consommation.getTypeNourriture() != null
                                && consommation.getTypeNourriture().getId() == type.getId())
                        .map(consommation -> {
                            BigDecimal quantite = consommation.getQuantite() != null
                                    ? consommation.getQuantite()
                                    : BigDecimal.ZERO;
                            BigDecimal prixApplicable = prixNourritureService.getPrixApplicable(type,
                                    consommation.getDate());
                            return quantite.multiply(prixApplicable);
                        })
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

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

    private void verifierQuantitePositive(BigDecimal quantite) {
        if (quantite == null || quantite.signum() <= 0) {
            throw new RuntimeException("La quantité de consommation doit être strictement positive.");
        }
    }

    private BigDecimal normaliserQuantite(BigDecimal quantite) {
        return quantite != null ? quantite : BigDecimal.ZERO;
    }

    private void verifierStockSuffisant(TypeNourriture typeNourriture, BigDecimal quantite) {
        BigDecimal disponible = quantiteStock(typeNourriture);
        if (disponible.compareTo(quantite) < 0) {
            throw new RuntimeException("Stock insuffisant pour cette consommation. Disponible : "
                    + disponible + ", demandé : " + quantite + ".");
        }
    }

    private void verifierStockSuffisantPourModification(TypeNourriture ancienType, BigDecimal ancienneQuantite,
            TypeNourriture nouveauType, BigDecimal nouvelleQuantite) {
        if (ancienType != null && nouveauType != null && ancienType.getId() == nouveauType.getId()) {
            BigDecimal disponibleApresAnnulation = quantiteStock(nouveauType).add(ancienneQuantite);
            if (disponibleApresAnnulation.compareTo(nouvelleQuantite) < 0) {
                throw new RuntimeException("Stock insuffisant pour cette modification. Disponible après ajustement : "
                        + disponibleApresAnnulation + ", demandé : " + nouvelleQuantite + ".");
            }
            return;
        }

        verifierStockSuffisant(nouveauType, nouvelleQuantite);
    }

    private BigDecimal quantiteStock(TypeNourriture typeNourriture) {
        if (typeNourriture == null) {
            return BigDecimal.ZERO;
        }

        for (StockNourriture stock : stockNourritureRepository.findAll()) {
            if (stock.getTypeNourriture() != null && stock.getTypeNourriture().getId() == typeNourriture.getId()) {
                return stock.getQuantiteActuelle() != null ? stock.getQuantiteActuelle() : BigDecimal.ZERO;
            }
        }

        return BigDecimal.ZERO;
    }

    private void creerMouvementConsommation(ConsommationJournaliere consommationJournaliere) {
        TypeMouvementStock typeConsommation = trouverTypeMouvementConsommation();

        MouvementStock mouvement = new MouvementStock();
        mouvement.setTypeNourriture(consommationJournaliere.getTypeNourriture());
        mouvement.setDate(consommationJournaliere.getDate() != null ? consommationJournaliere.getDate() : LocalDateTime.now());
        mouvement.setQuantite(consommationJournaliere.getQuantite());
        mouvement.setTypeMouvementStock(typeConsommation);
        mouvement.setPrixAchat(null);

        mouvementStockRepository.save(mouvement);
    }

    private MouvementStock trouverMouvementConsommation(ConsommationJournaliere consommationJournaliere) {
        if (consommationJournaliere == null || consommationJournaliere.getTypeNourriture() == null) {
            return null;
        }

        BigDecimal quantite = consommationJournaliere.getQuantite() != null ? consommationJournaliere.getQuantite() : BigDecimal.ZERO;
        LocalDateTime date = consommationJournaliere.getDate();
        Integer typeId = consommationJournaliere.getTypeNourriture().getId();

        return mouvementStockRepository.findAll().stream()
                .filter(mouvement -> mouvement.getTypeMouvementStock() != null
                        && mouvement.getTypeMouvementStock().getLibelle() != null
                        && mouvement.getTypeMouvementStock().getLibelle().toLowerCase(Locale.ROOT).contains("consomm")
                        && mouvement.getTypeNourriture() != null
                        && mouvement.getTypeNourriture().getId() == typeId
                        && ((date == null && mouvement.getDate() == null)
                                || (date != null && date.equals(mouvement.getDate())))
                        && ((mouvement.getQuantite() == null && quantite.signum() == 0)
                                || (mouvement.getQuantite() != null && mouvement.getQuantite().compareTo(quantite) == 0)))
                .findFirst()
                .orElse(null);
    }

    private TypeMouvementStock trouverTypeMouvementConsommation() {
        return typeMouvementStockService.getAll().stream()
                .filter(type -> type.getLibelle() != null
                        && type.getLibelle().toLowerCase(Locale.ROOT).contains("consomm"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Type de mouvement 'Consommation' introuvable."));
    }

    private void ajusterStockConsommation(TypeNourriture typeNourriture, BigDecimal quantite, boolean annulerAncienneValeur) {
        if (typeNourriture == null || quantite == null) {
            return;
        }

        BigDecimal variation = quantite.abs();
        if (variation.signum() == 0) {
            return;
        }

        StockNourriture stock = null;
        for (StockNourriture s : stockNourritureRepository.findAll()) {
            if (s.getTypeNourriture() != null && s.getTypeNourriture().getId() == typeNourriture.getId()) {
                stock = s;
                break;
            }
        }

        if (stock == null) {
            stock = new StockNourriture();
            stock.setTypeNourriture(typeNourriture);
            stock.setQuantiteActuelle(BigDecimal.ZERO);
        }

        BigDecimal courant = stock.getQuantiteActuelle() != null ? stock.getQuantiteActuelle() : BigDecimal.ZERO;
        courant = annulerAncienneValeur ? courant.add(variation) : courant.subtract(variation);

        stock.setQuantiteActuelle(courant);
        stockNourritureRepository.save(stock);
    }
}
