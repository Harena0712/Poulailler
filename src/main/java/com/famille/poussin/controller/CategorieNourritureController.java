package com.famille.poussin.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.dto.*;
import com.famille.poussin.model.*;
import com.famille.poussin.service.*;

@Controller
@RequestMapping("/configuration-nourriture")
public class CategorieNourritureController {

    // @Autowired
    // private StadeNourritureService stadeNourritureService;

    @Autowired
    private TypeNourritureService typeNourritureService;

    @Autowired
    private PrixNourritureService prixNourritureService;

    @Autowired
    private CategorieNourritureService categorieNourritureService;

    @Autowired
    private UniteService uniteService;

    @GetMapping
    public ModelAndView liste() {
        List<TypeNourritureAvecPrixDTO> typeNourrituresAvecPrix = prixNourritureService.listerAvecPrixActuel();
        List<TypeNourriture> typeNourritures = typeNourritureService.getAll();
        List<CategorieNourriture> categorieNourritures = categorieNourritureService.getAll();
        List<Unite> unites = uniteService.getAll();

        ModelAndView mv = new ModelAndView("configurationNourriture/liste");
        mv.addObject("typeNourrituresAvecPrix", typeNourrituresAvecPrix);
        mv.addObject("historiquePrix", prixNourritureService.getHistoriquePrixTousTypes());
        mv.addObject("typeNourritures", typeNourritures);
        mv.addObject("categorieNourritures", categorieNourritures);
        mv.addObject("categories", categorieNourritures);
        mv.addObject("unites", unites);
        mv.addObject("CategorieNourriture", new CategorieNourriture());
        mv.addObject("nouvelleCategorie", new CategorieNourriture());
        mv.addObject("TypeNourriture", new TypeNourriture());
        mv.addObject("TypeNourriturePrixDTO", new TypeNourriturePrixDTO());
        mv.addObject("nouveauType", new TypeNourriture());

        TypeNourriture typeNourritureInitial = new TypeNourriture();
        typeNourritureInitial.setCategorie(new CategorieNourriture());
        typeNourritureInitial.setUnite(new Unite());
        mv.addObject("nouveauTypePrix", new TypeNourriturePrixDTO(typeNourritureInitial, new PrixNourriture()));
        mv.addObject("nouveauPrix", new PrixNourriture());
        mv.addObject("activePage", "configuration-nourriture");
        mv.addObject("titrePage", "Configuration Nourriture");

        return mv;
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> getById(@PathVariable("id") int id) {
        CategorieNourriture categorie = categorieNourritureService.getById(id);
        Map<String, Object> m = new HashMap<>();

        m.put("id", categorie.getId());
        m.put("nom", categorie.getNom());
        m.put("utiliseStades", categorie.isUtiliseStades());

        return m;
    }

    @GetMapping(value = "/type/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> getTypeNourritureById(@PathVariable("id") int id) {
        TypeNourriture type = typeNourritureService.getById(id);
        PrixNourriture prixActuel = prixNourritureService.getPrixActuelEntity(type);

        Map<String, Object> response = new HashMap<>();
        response.put("id", type.getId());
        response.put("nom", type.getNom());

        Map<String, Object> categorie = new HashMap<>();
        if (type.getCategorie() != null) {
            categorie.put("id", type.getCategorie().getId());
            categorie.put("nom", type.getCategorie().getNom());
        }
        response.put("categorie", categorie);

        Map<String, Object> unite = new HashMap<>();
        if (type.getUnite() != null) {
            unite.put("id", type.getUnite().getId());
            unite.put("libelle", type.getUnite().getLibelle());
        }
        response.put("unite", unite);

        Map<String, Object> prix = new HashMap<>();
        if (prixActuel != null) {
            prix.put("prixkg", prixActuel.getPrixkg());
            prix.put("dateEffet", prixActuel.getDateEffet());
        }
        response.put("prixActuel", prix.isEmpty() ? null : prix);

        return response;
    }

    @PostMapping("/ajouter")
    public String ajouter(@ModelAttribute("nouvelleCategorie") CategorieNourriture categorie,
            RedirectAttributes redirectAttributes) {
        try {
            categorieNourritureService.save(categorie);
            redirectAttributes.addFlashAttribute("succes", "Catégorie ajoutée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible d'ajouter la catégorie. Vérifie le nom et réessaie.");
        }

        return "redirect:/configuration-nourriture";
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@ModelAttribute("CategorieNourriture") CategorieNourriture categorie,
            @PathVariable("id") Integer id,
            RedirectAttributes redirectAttributes) {

        try {
            CategorieNourriture existing = categorieNourritureService.getById(id);
            existing.setNom(categorie.getNom());
            categorieNourritureService.save(existing);

            redirectAttributes.addFlashAttribute("succes", "Catégorie modifiée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de modifier la catégorie. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/configuration-nourriture";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            CategorieNourriture categorie = categorieNourritureService.getById(id);
            categorieNourritureService.delete(categorie);
            redirectAttributes.addFlashAttribute("succes", "Catégorie supprimée avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", "Impossible de supprimer la catégorie.");
        }

        return "redirect:/configuration-nourriture";
    }

    @PostMapping("/type/{id}/supprimer")
    public String supprimerTypeNourriture(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            TypeNourriture type = typeNourritureService.getById(id);
            prixNourritureService.deleteByTypeNourriture(type);
            typeNourritureService.delete(type);
            redirectAttributes.addFlashAttribute("succes", "Type de nourriture supprimé avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", "Impossible de supprimer le type de nourriture.");
        }

        return "redirect:/configuration-nourriture";
    }

    @PostMapping("/type/ajouter")
    public String ajouterTypeAvecPrix(@ModelAttribute("nouveauTypePrix") TypeNourriturePrixDTO dto,
            RedirectAttributes redirectAttributes) {
        try {
            TypeNourriture typeNourriture = dto.getTypeNourriture();
            if (typeNourriture == null) {
                typeNourriture = new TypeNourriture();
            }

            if (typeNourriture.getCategorie() == null || typeNourriture.getCategorie().getId() == 0) {
                throw new IllegalArgumentException("La catégorie est obligatoire.");
            }
            if (typeNourriture.getUnite() == null || typeNourriture.getUnite().getId() == 0) {
                throw new IllegalArgumentException("L'unité est obligatoire.");
            }

            CategorieNourriture categorie = categorieNourritureService.getById(typeNourriture.getCategorie().getId());
            Unite unite = uniteService.getById(typeNourriture.getUnite().getId());

            typeNourriture.setCategorie(categorie);
            typeNourriture.setUnite(unite);
            typeNourritureService.save(typeNourriture);

            PrixNourriture prixNourriture = dto.getPrixNourriture();
            if (prixNourriture == null) {
                prixNourriture = new PrixNourriture();
            }
            prixNourriture.setTypeNourriture(typeNourriture);
            prixNourriture.setDateEffet(LocalDateTime.now());
            prixNourritureService.save(prixNourriture);

            redirectAttributes.addFlashAttribute("succes", "Type de nourriture ajouté avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible d'ajouter le type de nourriture. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/configuration-nourriture";
    }

    @PostMapping("/type/{id}/modifier")
    @Transactional
    public String modifierTypeAvecPrix(@PathVariable("id") Integer id,
            @RequestParam("nom") String nom,
            @RequestParam("categorieId") Integer categorieId,
            @RequestParam("uniteId") Integer uniteId,
            @RequestParam("prixkg") BigDecimal prixkg,
            @RequestParam(value = "dateEffet", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateEffet,
            RedirectAttributes redirectAttributes) {
        try {
            TypeNourriture type = typeNourritureService.getById(id);
            type.setNom(nom);
            type.setCategorie(categorieNourritureService.getById(categorieId));
            type.setUnite(uniteService.getById(uniteId));
            typeNourritureService.save(type);

            LocalDateTime nouvelleDateEffet = dateEffet != null ? dateEffet : LocalDateTime.now();
            PrixNourriture prixActuel = prixNourritureService.getPrixActuelEntity(type);
            boolean prixModifie = prixActuel == null
                    || prixActuel.getPrixkg() == null
                    || prixActuel.getPrixkg().compareTo(prixkg) != 0
                    || !nouvelleDateEffet.equals(prixActuel.getDateEffet());

            if (prixModifie) {
                // Un changement de prix est un nouvel évènement : modifier une
                // ligne existante réécrirait l'historique et fausserait les coûts passés.
                PrixNourriture nouveauPrix = new PrixNourriture();
                nouveauPrix.setTypeNourriture(type);
                nouveauPrix.setPrixkg(prixkg);
                nouveauPrix.setDateEffet(nouvelleDateEffet);
                prixNourritureService.save(nouveauPrix);
            }

            redirectAttributes.addFlashAttribute("succes", "Type de nourriture modifié avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur",
                    "Impossible de modifier le type de nourriture. Vérifie les informations saisies et réessaie.");
        }

        return "redirect:/configuration-nourriture";
    }

}
