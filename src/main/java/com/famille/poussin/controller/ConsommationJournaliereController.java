package com.famille.poussin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.model.*;
import com.famille.poussin.service.*;
import com.famille.poussin.dto.*;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

@Controller
@RequestMapping("/consommation-journaliere")
public class ConsommationJournaliereController {

    @Autowired
    private ConsommationJournaliereService consommationJournaliereService;

    @Autowired
    private TypeNourritureService typeNourritureService;

    @Autowired
    private LotService lotService;

    @GetMapping
    public ModelAndView liste() {
        List<ConsommationJournaliere> consommationJournalieres = consommationJournaliereService.getConsommationsDuJour();
        List<ResumeConsommationDTO> resumeConsommations = consommationJournaliereService.resumeParLot();
        
        List<TypeNourriture> typeNourritures = typeNourritureService.getAll();
        List<Lot> lots = lotService.getAll();

        ModelAndView mv = new ModelAndView("consommationJournalieres/liste");
        mv.addObject("ConsommationJournaliere", new ConsommationJournaliere());
        mv.addObject("consommationJournalieres", consommationJournalieres);
        mv.addObject("typeNourritures", typeNourritures);
        mv.addObject("lots", lots);
        mv.addObject("resumeConsommations", resumeConsommations);
        mv.addObject("activePage", "consommation");
        mv.addObject("titrePage", "Suivi journalier");

        return mv;
    }

    @PostMapping("/ajouter")
    public String ajout(@ModelAttribute("ConsommationJournaliere") ConsommationJournaliere consommationJournaliere, RedirectAttributes redirectAttributes) {

        try {
            consommationJournaliereService.ajouterConsommation(consommationJournaliere);

            redirectAttributes.addFlashAttribute("succes", "Consommation enregistré avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    e.getMessage() != null ? e.getMessage()
                            : "Impossible d'enregistrer la Consommation. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/consommation-journaliere";
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@PathVariable("id") int id,
            @RequestParam("lot") int lotId,
            @RequestParam("date") @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime date,
            @RequestParam("typeNourriture") int typeNourritureId,
            @RequestParam("quantite") BigDecimal quantite,
            RedirectAttributes redirectAttributes) {

        try {
            consommationJournaliereService.modifierConsommation(id, lotId, date, typeNourritureId, quantite);

            redirectAttributes.addFlashAttribute("succes", "Consommation modifiée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    e.getMessage() != null ? e.getMessage()
                            : "Impossible de modifier la consommation. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/consommation-journaliere";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            consommationJournaliereService.supprimerConsommation(id);
            redirectAttributes.addFlashAttribute("succes", "Consommation supprimée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", e.getMessage() != null ? e.getMessage()
                    : "Impossible de supprimer la consommation. Réessaie.");
        }

        return "redirect:/consommation-journaliere";
    }

    // @GetMapping("/{id}")
    // public ModelAndView detail(@PathVariable("id") Integer id) {
    //     Lot lot = lotService.getById(id);
    //     long ageLot = lotService.ageLot(id);
    //     double tauxSurvie = lotService.tauxSurvieLot(id);

    //     List<ObservationLot> observationLots = observationLotService.getAllByIdLot(lot);
    //     for (ObservationLot observationLot : observationLots) {
    //         System.out.println(observationLot.getDate());
    //         System.out.println(observationLot.getObservation());
    //     }

    //     ModelAndView mv = new ModelAndView("lot/detail");
    //     mv.addObject("lot", lot);
    //     mv.addObject("observationLots", observationLots);
    //     mv.addObject("ageLot", ageLot);
    //     mv.addObject("tauxSurvie", tauxSurvie);
    //     mv.addObject("numLot", id);
    //     mv.addObject("nouvelleObservation", new String());
    //     mv.addObject("activePage", "lots");
    //     mv.addObject("titrePage", "Poussins / Lots");

    //     return mv;
    // }

    // @PostMapping("/{id}/observation")
    // public String observation(@RequestParam("observation") String observation, @PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        
    //     try {
    //         Lot lot = lotService.getById(id);
    //         ObservationLot observationLot = new ObservationLot(lot, observation);

    //         observationLotService.save(observationLot);

    //         redirectAttributes.addFlashAttribute("succes", "L'observation a été ajouter avec succès.");
    //     } catch (Exception e) {
    //          e.printStackTrace();
    //         redirectAttributes.addFlashAttribute("erreur", "Erreur lors de l'ajout de l'observation");
    //     }

    //     return "redirect:/lots/" + id;
    // }

    // @PostMapping("/{id}/supprimer")
    // public String suppression(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {

    //     try {
    //         Lot lot = lotService.getById(id);
    //         lotService.delete(lot);

    //         redirectAttributes.addFlashAttribute("succes", "Le lot a été supprimer avec succès.");
    //     } catch (Exception e) {
    //         redirectAttributes.addFlashAttribute("erreur", "Impossible de supprimer le lot");
    //     }

    //     return "redirect:/lots";
    // }
}
