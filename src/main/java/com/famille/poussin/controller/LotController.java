package com.famille.poussin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.model.*;
import com.famille.poussin.service.*;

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
        for (ObservationLot observationLot : observationLots) {
            System.out.println(observationLot.getDate());
            System.out.println(observationLot.getObservation());
        }

        ModelAndView mv = new ModelAndView("lot/detail");
        mv.addObject("lot", lot);
        mv.addObject("observationLots", observationLots);
        mv.addObject("ageLot", ageLot);
        mv.addObject("tauxSurvie", tauxSurvie);
        mv.addObject("numLot", id);
        mv.addObject("nouvelleObservation", new String());
        mv.addObject("activePage", "lots");
        mv.addObject("titrePage", "Poussins / Lots");

        return mv;
    }

    @PostMapping("/{id}/observation")
    public String observation(@RequestParam("observation") String observation, @PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        
        try {
            Lot lot = lotService.getById(id);
            ObservationLot observationLot = new ObservationLot(lot, observation);

            observationLotService.save(observationLot);

            redirectAttributes.addFlashAttribute("succes", "L'observation a été ajouter avec succès.");
        } catch (Exception e) {
             e.printStackTrace();
            redirectAttributes.addFlashAttribute("erreur", "Erreur lors de l'ajout de l'observation");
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