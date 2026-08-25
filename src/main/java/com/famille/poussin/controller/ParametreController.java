package com.famille.poussin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.famille.poussin.dto.ParametreDTO;
import com.famille.poussin.dto.ParametrePageDTO;
import com.famille.poussin.model.CauseMortalite;
import com.famille.poussin.model.StatutLot;
import com.famille.poussin.model.StatutVaccinTraitement;
import com.famille.poussin.model.TypeMouvementStock;
import com.famille.poussin.model.TypeVaccintraitement;
import com.famille.poussin.model.Unite;
import com.famille.poussin.service.CauseMortaliteService;
import com.famille.poussin.service.StatutLotService;
import com.famille.poussin.service.StatutVaccinTraitementService;
import com.famille.poussin.service.TypeMouvementStockService;
import com.famille.poussin.service.TypeVaccintraitementService;
import com.famille.poussin.service.UniteService;

@Controller
@RequestMapping("/parametres")
public class ParametreController {

    private static final List<ParametrePageDTO> PAGES = List.of(
            new ParametrePageDTO("causes-mortalite", "Causes de mortalité",
                    "Les raisons proposées lors de l'enregistrement d'une perte."),
            new ParametrePageDTO("unites", "Unités", "Les unités utilisées pour les types de nourriture."),
            new ParametrePageDTO("mouvements-stock", "Types de mouvements de stock",
                    "Les libellés des entrées et sorties de nourriture."),
            new ParametrePageDTO("types-vaccin-traitement", "Types de vaccins et traitements",
                    "Les catégories proposées pour chaque soin."),
            new ParametrePageDTO("statuts-vaccin-traitement", "Statuts de vaccins et traitements",
                    "Les états de suivi disponibles pour les soins."),
            new ParametrePageDTO("statuts-lot", "Statuts de lots", "Les états possibles d'un lot de poussins."));

    @Autowired private CauseMortaliteService causeMortaliteService;
    @Autowired private UniteService uniteService;
    @Autowired private TypeMouvementStockService typeMouvementStockService;
    @Autowired private TypeVaccintraitementService typeVaccintraitementService;
    @Autowired private StatutVaccinTraitementService statutVaccinTraitementService;
    @Autowired private StatutLotService statutLotService;

    @GetMapping
    public String accueil() {
        return redirection(PAGES.getFirst().getCode());
    }

    @GetMapping("/{code}")
    public ModelAndView liste(@PathVariable String code) {
        ParametrePageDTO page = pagePour(code);
        ModelAndView mv = new ModelAndView("parametres/liste");
        mv.addObject("page", page);
        mv.addObject("pages", PAGES);
        mv.addObject("parametres", lister(code));
        mv.addObject("activePage", "parametres");
        mv.addObject("titrePage", page.getTitre());
        return mv;
    }

    @PostMapping("/{code}/ajouter")
    public String ajouter(@PathVariable String code, @RequestParam String libelle, RedirectAttributes redirectAttributes) {
        try {
            creer(code, libelleValide(libelle));
            redirectAttributes.addFlashAttribute("succes", "Élément ajouté avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", messageErreur(e, "Impossible d'ajouter cet élément."));
        }
        return redirection(code);
    }

    @PostMapping("/{code}/{id}/modifier")
    public String modifier(@PathVariable String code, @PathVariable int id, @RequestParam String libelle,
            RedirectAttributes redirectAttributes) {
        try {
            modifier(code, id, libelleValide(libelle));
            redirectAttributes.addFlashAttribute("succes", "Élément modifié avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", messageErreur(e, "Impossible de modifier cet élément."));
        }
        return redirection(code);
    }

    @PostMapping("/{code}/{id}/supprimer")
    public String supprimer(@PathVariable String code, @PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            supprimer(code, id);
            redirectAttributes.addFlashAttribute("succes", "Élément supprimé avec succès.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", messageErreur(e,
                    "Impossible de supprimer cet élément car il est peut-être déjà utilisé."));
        }
        return redirection(code);
    }

    private List<ParametreDTO> lister(String code) {
        return switch (code) {
            case "causes-mortalite" -> causeMortaliteService.getAll().stream()
                    .map(item -> new ParametreDTO(item.getId(), item.getLibelle())).toList();
            case "unites" -> uniteService.getAll().stream()
                    .map(item -> new ParametreDTO(item.getId(), item.getLibelle())).toList();
            case "mouvements-stock" -> typeMouvementStockService.getAll().stream()
                    .map(item -> new ParametreDTO(item.getId(), item.getLibelle())).toList();
            case "types-vaccin-traitement" -> typeVaccintraitementService.getAll().stream()
                    .map(item -> new ParametreDTO(item.getId(), item.getLibelle())).toList();
            case "statuts-vaccin-traitement" -> statutVaccinTraitementService.getAll().stream()
                    .map(item -> new ParametreDTO(item.getId(), item.getLibelle())).toList();
            case "statuts-lot" -> statutLotService.getAll().stream()
                    .map(item -> new ParametreDTO(item.getId(), item.getLibelle())).toList();
            default -> throw new IllegalArgumentException("Page de paramétrage inconnue.");
        };
    }

    private void creer(String code, String libelle) {
        switch (code) {
            case "causes-mortalite" -> causeMortaliteService.save(new CauseMortalite(libelle));
            case "unites" -> uniteService.save(new Unite(libelle));
            case "mouvements-stock" -> typeMouvementStockService.save(new TypeMouvementStock(libelle));
            case "types-vaccin-traitement" -> typeVaccintraitementService.save(new TypeVaccintraitement(libelle));
            case "statuts-vaccin-traitement" -> statutVaccinTraitementService.save(new StatutVaccinTraitement(libelle));
            case "statuts-lot" -> statutLotService.save(new StatutLot(libelle));
            default -> throw new IllegalArgumentException("Page de paramétrage inconnue.");
        }
    }

    private void modifier(String code, int id, String libelle) {
        switch (code) {
            case "causes-mortalite" -> { CauseMortalite item = causeMortaliteService.getById(id); item.setLibelle(libelle); causeMortaliteService.save(item); }
            case "unites" -> { Unite item = uniteService.getById(id); item.setLibelle(libelle); uniteService.save(item); }
            case "mouvements-stock" -> { TypeMouvementStock item = typeMouvementStockService.getById(id); item.setLibelle(libelle); typeMouvementStockService.save(item); }
            case "types-vaccin-traitement" -> { TypeVaccintraitement item = typeVaccintraitementService.getById(id); item.setLibelle(libelle); typeVaccintraitementService.save(item); }
            case "statuts-vaccin-traitement" -> { StatutVaccinTraitement item = statutVaccinTraitementService.getById(id); item.setLibelle(libelle); statutVaccinTraitementService.save(item); }
            case "statuts-lot" -> { StatutLot item = statutLotService.getById(id); item.setLibelle(libelle); statutLotService.save(item); }
            default -> throw new IllegalArgumentException("Page de paramétrage inconnue.");
        }
    }

    private void supprimer(String code, int id) {
        switch (code) {
            case "causes-mortalite" -> causeMortaliteService.delete(causeMortaliteService.getById(id));
            case "unites" -> uniteService.delete(uniteService.getById(id));
            case "mouvements-stock" -> typeMouvementStockService.delete(typeMouvementStockService.getById(id));
            case "types-vaccin-traitement" -> typeVaccintraitementService.delete(typeVaccintraitementService.getById(id));
            case "statuts-vaccin-traitement" -> statutVaccinTraitementService.delete(statutVaccinTraitementService.getById(id));
            case "statuts-lot" -> statutLotService.delete(statutLotService.getById(id));
            default -> throw new IllegalArgumentException("Page de paramétrage inconnue.");
        }
    }

    private ParametrePageDTO pagePour(String code) {
        return PAGES.stream().filter(page -> page.getCode().equals(code)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Page de paramétrage inconnue."));
    }

    private String libelleValide(String libelle) {
        if (libelle == null || libelle.isBlank()) throw new IllegalArgumentException("Le libellé est obligatoire.");
        return libelle.trim();
    }

    private String redirection(String code) { return "redirect:/parametres/" + code; }
    private String messageErreur(Exception e, String defaut) { return e.getMessage() != null ? e.getMessage() : defaut; }
}
