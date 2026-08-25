package com.famille.poussin.controller;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.model.*;
import com.famille.poussin.service.*;

@Controller
@RequestMapping("/mortalite")
public class MortaliteController {

    @Autowired
    private MortaliteService mortaliteService;

    @Autowired
    private LotService lotService;

    @Autowired
    private CauseMortaliteService causeMortaliteService;
    
    @GetMapping
    public ModelAndView liste() {
        List<Mortalite> mortalites = mortaliteService.getAll();
        List<Lot> lots = lotService.getAll();
        List<CauseMortalite> causeMortalites = causeMortaliteService.getAll();
        int nbPoussinReste = lotService.nbPoussinReste();
        int totalNbMort = mortaliteService.totalNbMort();
        double tauxMortalite = mortaliteService.tauxMortalite();

        ModelAndView mv = new ModelAndView("mortalite/liste");
        mv.addObject("mortalites", mortalites);
        mv.addObject("lots", lots);
        mv.addObject("causeMortalites", causeMortalites);
        mv.addObject("nbPoussinReste", nbPoussinReste);
        mv.addObject("totalNbMort", totalNbMort);
        mv.addObject("tauxMortalite", tauxMortalite);
        mv.addObject("Mortalite", new Mortalite());
        mv.addObject("activePage", "mortalite");
        mv.addObject("titrePage", "Mortalité");

        return mv;
    }

    @PostMapping("/ajouter")
    public String ajouter(@ModelAttribute("Mortalite") Mortalite mortalite, RedirectAttributes redirectAttributes) {

        try {
            mortaliteService.save(mortalite);

            redirectAttributes.addFlashAttribute("succes", "Perte(s) enregistré avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible d'enregistrer la perte. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/mortalite";
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> getById(@PathVariable("id") int id) {
        Mortalite mort = mortaliteService.getById(id);
        Map<String, Object> m = new HashMap<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        m.put("id", mort.getId());
        if (mort.getDate() != null) m.put("date", mort.getDate().format(fmt));
        m.put("nombre", mort.getNombre());
        m.put("notes", mort.getNotes());

        if (mort.getLot() != null) {
            Map<String, Object> lot = new HashMap<>();
            lot.put("id", mort.getLot().getId());
            lot.put("nom", mort.getLot().getNom());
            m.put("lot", lot);
        }

        if (mort.getCause() != null) {
            Map<String, Object> st = new HashMap<>();
            st.put("id", mort.getCause().getId());
            st.put("libelle", mort.getCause().getLibelle());
            m.put("cause", st);
        }

        return m;
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@ModelAttribute("Mortalite") Mortalite mortalite, RedirectAttributes redirectAttributes) {

        try {
            mortaliteService.save(mortalite); 
            
            redirectAttributes.addFlashAttribute("succes", "Perte modifiée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de modifier la perte. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/mortalite";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            Mortalite mortalite = mortaliteService.getById(id);
            mortaliteService.delete(mortalite);

            redirectAttributes.addFlashAttribute("succes", "Perte supprimée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de supprimer la perte. Réessaie.");
        }

        return "redirect:/mortalite";
    }


}