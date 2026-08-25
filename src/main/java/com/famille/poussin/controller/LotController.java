package com.famille.poussin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.model.*;
import com.famille.poussin.service.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/lots")
public class LotController {

    @Autowired
    private LotService lotService;

    @Autowired
    private StatutLotService statutlotService;

    @Autowired
    private ObservationLotService observationLotService;

    @Autowired
    private VaccinTraitementService vaccinTraitementService;

    @Autowired
    private VenteService venteService;

    @GetMapping
    public ModelAndView liste() {
        List<Lot> lots = lotService.getAll();

        ModelAndView mv = new ModelAndView("lot/liste");
        mv.addObject("lots", lots);
        mv.addObject("nouvelleLot", new Lot());
        mv.addObject("activePage", "lots");
        mv.addObject("titrePage", "Poussins / Lots");

        return mv;
    }

    @PostMapping("/ajouter")
    public String ajout(@ModelAttribute("nouvelleLot") Lot lot, RedirectAttributes redirectAttributes) {

        try {
            StatutLot statut = statutlotService.getByLibelle("En cours");

            lot.setEffectifActuel(lot.getEffectifInitial());
            lot.setStatutLot(statut);

            lotService.save(lot);

            redirectAttributes.addFlashAttribute("succes", "Nouveau lot enregistré avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de créer le lot. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/lots";
    }

    @GetMapping("/{id}")
    public ModelAndView detail(@PathVariable("id") Integer id) {
        Lot lot = lotService.getById(id);
        long ageLot = lotService.ageLot(id);
        double tauxSurvie = lotService.tauxSurvieLot(id);

        List<ObservationLot> observationLots = observationLotService.getAllByIdLot(lot);
        List<VaccinTraitement> vaccinTraitements = vaccinTraitementService.getAllByLot(lot);
        List<Vente> ventesLot = venteService.getAllByIdLot(lot);

        ModelAndView mv = new ModelAndView("lot/detail");
        mv.addObject("lot", lot);
        mv.addObject("observationLots", observationLots);
        mv.addObject("vaccinTraitements", vaccinTraitements);
        mv.addObject("ventesLot", ventesLot);
        mv.addObject("ageLot", ageLot);
        mv.addObject("tauxSurvie", tauxSurvie);
        mv.addObject("numLot", id);
        mv.addObject("nouvelleObservation", new String());
        mv.addObject("dateObservation", LocalDateTime.now());
        mv.addObject("activePage", "lots");
        mv.addObject("titrePage", "Poussins / Lots");

        return mv;
    }

    @PostMapping("/{id}/observation")
    public String observation(@RequestParam("observation") String observation,
            @RequestParam("date") @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime date,
            @PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        
        try {
            Lot lot = lotService.getById(id);
            if (observation == null || observation.isBlank()) {
                throw new IllegalArgumentException("L'observation est obligatoire.");
            }
            ObservationLot observationLot = new ObservationLot(lot, observation.trim());
            observationLot.setDate(date);

            observationLotService.save(observationLot);

            redirectAttributes.addFlashAttribute("succes", "L'observation a été ajouter avec succès.");
        } catch (Exception e) {
             e.printStackTrace();
            redirectAttributes.addFlashAttribute("erreur", "Erreur lors de l'ajout de l'observation");
        }

        return "redirect:/lots/" + id;
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@PathVariable("id") Integer id,
            @RequestParam String nom,
            @RequestParam LocalDate dateDebut,
            @RequestParam int effectifInitial,
            @RequestParam int effectifActuel,
            @RequestParam(required = false) String fournisseur,
            @RequestParam(required = false) String notes,
            RedirectAttributes redirectAttributes) {
        try {
            if (nom == null || nom.isBlank()) {
                throw new IllegalArgumentException("Le nom du lot est obligatoire.");
            }
            if (effectifInitial < 1) {
                throw new IllegalArgumentException("L'effectif initial doit être supérieur à zéro.");
            }
            if (effectifActuel < 0 || effectifActuel > effectifInitial) {
                throw new IllegalArgumentException("L'effectif actuel doit être compris entre 0 et l'effectif initial.");
            }

            Lot lot = lotService.getById(id);
            lot.setNom(nom.trim());
            lot.setDateDebut(dateDebut.atStartOfDay());
            lot.setEffectifInitial(effectifInitial);
            lot.setEffectifActuel(effectifActuel);
            lot.setFournisseur(fournisseur == null || fournisseur.isBlank() ? null : fournisseur.trim());
            lot.setNotes(notes == null || notes.isBlank() ? null : notes.trim());
            lot.setUpdatedAt(LocalDateTime.now());
            lotService.save(lot);

            redirectAttributes.addFlashAttribute("succes", "Les informations du lot ont été mises à jour.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", e.getMessage() != null
                    ? e.getMessage()
                    : "Impossible de modifier les informations du lot.");
        }
        return "redirect:/lots/" + id;
    }

    @PostMapping("/{id}/supprimer")
    public String suppression(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {

        try {
            Lot lot = lotService.getById(id);
            lotService.delete(lot);

            redirectAttributes.addFlashAttribute("succes", "Le lot a été supprimer avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", "Impossible de supprimer le lot");
        }

        return "redirect:/lots";
    }
}
