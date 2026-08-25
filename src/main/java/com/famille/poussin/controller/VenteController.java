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
@RequestMapping("/ventes")
public class VenteController {

    @Autowired
    private LotService lotService;

    @Autowired
    private VenteService venteService;

    @GetMapping
    public ModelAndView liste() {
        List<Lot> lots = lotService.getAll();
        List<Vente> ventes = venteService.getAll();

        int totalVendue = venteService.totalVendue();
        double totalRevenu = venteService.totalRevenu();

        ModelAndView mv = new ModelAndView("vente/liste");
        mv.addObject("lots", lots);
        mv.addObject("ventes", ventes);
        mv.addObject("totalVendue", totalVendue);
        mv.addObject("totalRevenu", totalRevenu);
        mv.addObject("Vente", new Vente());
        mv.addObject("activePage", "ventes");
        mv.addObject("titrePage", "Ventes");

        return mv;
    }

    @PostMapping("/ajouter")
    public String ajouter(@ModelAttribute("Vente") Vente vente, RedirectAttributes redirectAttributes) {

        try {
            if (vente.getQuantiteVendue() <= vente.getLot().getEffectifActuel()) {

                venteService.save(vente);
                venteService.updateInfoLot();

                redirectAttributes.addFlashAttribute("succes", "Vente enregistré avec succès.");
            }
            else {
            redirectAttributes.addFlashAttribute("erreur",
                    "Le nombre de poule a vendre doit etre inferieur aux effectif actuel dans le lot");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible d'enregistrer la vente. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/ventes";
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> getById(@PathVariable("id") int id) {
        Vente vente = venteService.getById(id);
        Map<String, Object> m = new HashMap<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        m.put("id", vente.getId());
        if (vente.getDate() != null) m.put("date", vente.getDate().format(fmt));
        m.put("quantite", vente.getQuantiteVendue());
        m.put("poids", vente.getPoidsTotal());
        m.put("prix", vente.getPrixTotal());
        m.put("acheteur", vente.getAcheteur());

        if (vente.getLot() != null) {
            Map<String, Object> lot = new HashMap<>();
            lot.put("id", vente.getLot().getId());
            lot.put("nom", vente.getLot().getNom());
            m.put("lot", lot);
        }

        return m;
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@ModelAttribute("Vente") Vente vente, RedirectAttributes redirectAttributes) {

        try {
            venteService.save(vente); 
            venteService.updateInfoLot();
            
            redirectAttributes.addFlashAttribute("succes", "Vente modifiée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de modifier la vente. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/ventes";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            Vente vente = venteService.getById(id);
            venteService.delete(vente);
            venteService.updateInfoLot();

            redirectAttributes.addFlashAttribute("succes", "Vente supprimée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de supprimer la vente. Réessaie.");
        }

        return "redirect:/ventes";
    }
}
