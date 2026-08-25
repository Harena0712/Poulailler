package com.famille.poussin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.model.*;
import com.famille.poussin.service.*;

@Controller
@RequestMapping("/vaccin-traitement")
public class VaccinTraitementController {

    @Autowired
    private LotService lotService;

    @Autowired
    private VaccinTraitementService vaccinTraitementService;

    @Autowired
    private TypeVaccintraitementService typeVaccintraitementService;

    @Autowired
    private StatutVaccinTraitementService statutVaccinTraitementService;

    @GetMapping
    public ModelAndView liste() {
        List<Lot> lots = lotService.getAll();
        List<VaccinTraitement> vaccinTraitements = vaccinTraitementService.getAll();
        List<TypeVaccintraitement> typeVaccintraitements = typeVaccintraitementService.getAll();
        List<StatutVaccinTraitement> statutVaccinTraitements = statutVaccinTraitementService.getAll();

        ModelAndView mv = new ModelAndView("vaccinTraitement/liste");
        mv.addObject("lots", lots);
        mv.addObject("vaccinTraitements", vaccinTraitements);
        mv.addObject("typeVaccintraitements", typeVaccintraitements);
        mv.addObject("statutVaccinTraitements", statutVaccinTraitements);
        mv.addObject("VaccinTraitement", new VaccinTraitement());
        mv.addObject("activePage", "vaccins");
        mv.addObject("titrePage", "Vaccins & traitements");

        return mv;
    }

    @PostMapping("/ajouter")
    public String ajout(@ModelAttribute("VaccinTraitement") VaccinTraitement vaccinTraitement, RedirectAttributes redirectAttributes) {

        try {
            vaccinTraitementService.save(vaccinTraitement);

            redirectAttributes.addFlashAttribute("succes", "Vaccin/traitement enregistré avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible d'enregistrer le vaccin/traitement. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/vaccin-traitement";
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> getById(@PathVariable("id") int id) {
        VaccinTraitement v = vaccinTraitementService.getById(id);
        Map<String, Object> m = new HashMap<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        m.put("id", v.getId());
        if (v.getDate() != null) m.put("date", v.getDate().format(fmt));
        m.put("produit", v.getProduit());
        m.put("cout", v.getCout() != null ? v.getCout().toString() : null);
        m.put("notes", v.getNotes());

        if (v.getLot() != null) {
            Map<String, Object> lot = new HashMap<>();
            lot.put("id", v.getLot().getId());
            lot.put("nom", v.getLot().getNom());
            m.put("lot", lot);
        }

        if (v.getTypeVaccintraitement() != null) {
            Map<String, Object> type = new HashMap<>();
            type.put("id", v.getTypeVaccintraitement().getId());
            type.put("libelle", v.getTypeVaccintraitement().getLibelle());
            m.put("typeVaccintraitement", type);
        }

        if (v.getStatut() != null) {
            Map<String, Object> st = new HashMap<>();
            st.put("id", v.getStatut().getId());
            st.put("libelle", v.getStatut().getLibelle());
            m.put("statut", st);
        }

        return m;
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@ModelAttribute("VaccinTraitement") VaccinTraitement vaccinTraitement, RedirectAttributes redirectAttributes) {

        try {
            vaccinTraitementService.save(vaccinTraitement);

            redirectAttributes.addFlashAttribute("succes", "Vaccin/traitement modifié avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de modifier le vaccin/traitement. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/vaccin-traitement";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            VaccinTraitement vaccinTraitement = vaccinTraitementService.getById(id);
            vaccinTraitementService.delete(vaccinTraitement);

            redirectAttributes.addFlashAttribute("succes", "Vaccin/traitement supprimé avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de supprimer le vaccin/traitement. Réessaie.");
        }

        return "redirect:/vaccin-traitement";
    }

}