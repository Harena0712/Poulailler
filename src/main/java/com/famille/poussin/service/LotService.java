package com.famille.poussin.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.famille.poussin.model.Lot;
import com.famille.poussin.model.Mortalite;
import com.famille.poussin.model.Vente;
import com.famille.poussin.repository.LotRepository;
import com.famille.poussin.repository.MortaliteRepository;
import com.famille.poussin.repository.VenteRepository;

@Service
public class LotService {

    @Autowired
    private LotRepository repo;

    @Autowired
    private MortaliteRepository mortaliteRepository;

    @Autowired
    private VenteRepository venteRepository;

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

    public Lot getByNom(String nom) {
        return repo.findByNom(nom)
                .orElseThrow(() -> new RuntimeException("Lot introuvable : " + nom));
    }

    public double tauxSurvieLot(int id) {
        Lot lot = getById(id);
        int nbMort = 0;
        List<Mortalite> mortalites = mortaliteRepository.findByLot(lot);
        for (Mortalite mortalite : mortalites) {
            nbMort += mortalite.getNombre();
        }

        double taux = (((double) lot.getEffectifInitial() - nbMort) / (double) lot.getEffectifInitial()) * 100;
        return taux;
    }

    public long ageLot(int id) {
        LocalDateTime dateDebut = getById(id).getDateDebut();
        long jours = ChronoUnit.DAYS.between(dateDebut, LocalDateTime.now());
        return jours;
    }

    public int totalNbInitial() {
        int nbInitial = 0;
        List<Lot> lots = getAll();

        for (Lot lot : lots) {
            nbInitial += lot.getEffectifInitial();
        }

        return nbInitial;
    }

    public int nbPoussinReste() {
        int nbReste = 0;
        List<Lot> lots = getAll();

        for (Lot lot : lots) {
            nbReste += lot.getEffectifActuel();
        }

        return nbReste;
    }

    public void updateNbReste() {
        List<Lot> lots = getAll();

        for (Lot lot : lots) {
            int nbMort = 0;
            List<Mortalite> mortalites = mortaliteRepository.findByLot(lot);
            for (Mortalite mortalite : mortalites) {
                nbMort += mortalite.getNombre();
            }
            int nbVendu = 0;
            List<Vente> ventes = venteRepository.findByLot(lot);
            for (Vente vente : ventes) {
                nbVendu += vente.getQuantiteVendue();
            }

            int effectifActuelle = lot.getEffectifInitial() - nbMort - nbVendu;
            if (effectifActuelle < 0) {
                effectifActuelle = 0;
            }
            lot.setEffectifActuel(effectifActuelle);
            save(lot);
        }
    }

    public double prixAchatToutLot() {
        double total = 0.0;
        List<Lot> lots = getAll();
        for (Lot l : lots) {
            if (l.getPrixAchat() != null) {
                total += l.getPrixAchat().doubleValue() * l.getEffectifInitial();
            }
        }
        return total;
    }

}
