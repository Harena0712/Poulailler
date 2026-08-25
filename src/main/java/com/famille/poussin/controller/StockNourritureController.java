package com.famille.poussin.controller;

import java.time.*;
import java.util.*;
import java.time.format.*;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;

import com.famille.poussin.model.*;
import com.famille.poussin.service.*;

@Controller
@RequestMapping("/stock-nourriture")
public class StockNourritureController {

    @Autowired
    private StockNourritureService stockNourritureService;

    @Autowired
    private MouvementStockService mouvementStockService;

    // @Autowired
    // private TypeMouvementStockService typeMouvementStockService;

    @Autowired
    private TypeNourritureService typeNourritureService;

    @Autowired
    private TypeMouvementStockService typeMouvementStockService;

    @GetMapping
    public ModelAndView liste() {
        List<StockNourriture> stocks = stockNourritureService.getAll();
        List<MouvementStock> mouvements = mouvementStockService.getAll();
        List<TypeNourriture> types = typeNourritureService.getAll();

        ModelAndView mv = new ModelAndView("stockNourriture/liste");
        mv.addObject("stockNourritures", stocks);
        mv.addObject("mouvementsStock", mouvements);
        mv.addObject("typeMouvementStocks", typeMouvementStockService.getAll());
        mv.addObject("typeNourritures", types);
        // chunk types into rows of 4 for template display
        List<List<TypeNourriture>> typeRows = new ArrayList<>();
        List<TypeNourriture> current = new ArrayList<>();
        for (TypeNourriture t : types) {
            current.add(t);
            if (current.size() == 4) {
                typeRows.add(current);
                current = new ArrayList<>();
            }
        }
        if (!current.isEmpty()) {
            // do NOT pad: keep only real types so number of blocks equals number of types
            typeRows.add(current);
        }
        mv.addObject("typeRows", typeRows);
        // Remaining quantities computed from movements (initialized to 0 for types without movements)
        mv.addObject("remainingQuantities", mouvementStockService.getRemainingQuantitiesByType());
        // hard-coded low threshold (2 units for all types)
        mv.addObject("lowThreshold", BigDecimal.valueOf(2));
        mv.addObject("MouvementStock", new MouvementStock());
        mv.addObject("activePage", "stock-nourriture");
        mv.addObject("titrePage", "Stock nourriture");

        return mv;
    }

    @PostMapping("/ajouter")
    @Transactional
    public String ajouter(
            @RequestParam("typeNourritureId") Integer typeNourritureId,
            @RequestParam("typeMouvementStockId") Integer typeMouvementStockId,
            @RequestParam("quantite") String quantiteStr,
            @RequestParam(value = "date", required = false) String dateStr,
            @RequestParam(value = "prixAchat", required = false) String prixStr,
            @RequestParam(value = "motif", required = false) String motif,
            RedirectAttributes redirectAttributes) {

        try {
            TypeNourriture type = typeNourritureService.getById(typeNourritureId);
            TypeMouvementStock typeMvt = typeMouvementStockService.getById(typeMouvementStockId);

            // parse quantity
            BigDecimal quantite = BigDecimal.ZERO;
            if (quantiteStr != null && !quantiteStr.isBlank()) {
                String qClean = quantiteStr.replace(',', '.').replaceAll("[^0-9.\\-]", "");
                quantite = new BigDecimal(qClean);
            }

            verifierStockSuffisantPourAjout(type, typeMvt, quantite);

            // parse date (accept dd/MM/yyyy or ISO)
            LocalDateTime date = LocalDateTime.now();
            if (dateStr != null && !dateStr.isBlank()) {
                DateTimeFormatter d1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                try {
                    LocalDate ld = LocalDate.parse(dateStr, d1);
                    date = ld.atStartOfDay();
                } catch (DateTimeParseException ex) {
                    try {
                        date = LocalDateTime.parse(dateStr);
                    } catch (DateTimeParseException ex2) {
                        date = LocalDateTime.now();
                    }
                }
            }

            BigDecimal prix = null;
            if (prixStr != null && !prixStr.isBlank()) {
                String p = prixStr.replace(',', '.').replaceAll("[^0-9.\\-]", "");
                prix = new BigDecimal(p);
            }

            MouvementStock mv = new MouvementStock();
            mv.setTypeNourriture(type);
            mv.setTypeMouvementStock(typeMvt);
            mv.setQuantite(quantite);
            mv.setDate(date);
            mv.setPrixAchat(prix);

            // save mouvement
            mouvementStockService.save(mv);

            // update stock
            List<StockNourriture> stocks = stockNourritureService.getAll();
            StockNourriture stock = null;
            for (StockNourriture s : stocks) {
                if (s.getTypeNourriture() != null && s.getTypeNourriture().getId() == type.getId()) {
                    stock = s;
                    break;
                }
            }
            if (stock == null) {
                stock = new StockNourriture();
                stock.setTypeNourriture(type);
                stock.setQuantiteActuelle(BigDecimal.ZERO);
            }

            // determine if movement is entry
            boolean isEntry = false;
            if (typeMvt != null && typeMvt.getLibelle() != null) {
                String low = typeMvt.getLibelle().toLowerCase();
                if (low.contains("achat") || low.contains("entrée") || low.contains("entree") || low.contains("reapprovisionnement") || low.contains("réapprovisionnement")) {
                    isEntry = true;
                }
            }

            BigDecimal current = stock.getQuantiteActuelle() == null ? BigDecimal.ZERO : stock.getQuantiteActuelle();
            if (isEntry) current = current.add(quantite); else current = current.subtract(quantite);
            stock.setQuantiteActuelle(current);
            stockNourritureService.save(stock);

            redirectAttributes.addFlashAttribute("succes", "Mouvement enregistré.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", "Impossible d'enregistrer le mouvement : " + e.getMessage());
        }

        return "redirect:/stock-nourriture";
    }

    @PostMapping("/{id}/modifier")
    @Transactional
    public String modifier(@PathVariable("id") Integer id,
            @RequestParam("typeNourritureId") Integer typeNourritureId,
            @RequestParam("typeMouvementStockId") Integer typeMouvementStockId,
            @RequestParam("quantite") String quantiteStr,
            @RequestParam(value = "date", required = false) String dateStr,
            @RequestParam(value = "prixAchat", required = false) String prixStr,
            RedirectAttributes redirectAttributes) {

        try {
            com.famille.poussin.model.MouvementStock existing = mouvementStockService.getById(id);

            com.famille.poussin.model.TypeNourriture newType = typeNourritureService.getById(typeNourritureId);
            com.famille.poussin.model.TypeMouvementStock newTypeMvt = typeMouvementStockService.getById(typeMouvementStockId);

            BigDecimal newQuantite = BigDecimal.ZERO;
            if (quantiteStr != null && !quantiteStr.isBlank()) {
                String qClean = quantiteStr.replace(',', '.').replaceAll("[^0-9.\\-]", "");
                newQuantite = new BigDecimal(qClean);
            }

            LocalDateTime newDate = existing.getDate() != null ? existing.getDate() : LocalDateTime.now();
            if (dateStr != null && !dateStr.isBlank()) {
                try {
                    newDate = LocalDateTime.parse(dateStr);
                } catch (DateTimeParseException ex) {
                    try {
                        DateTimeFormatter d1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        LocalDate ld = LocalDate.parse(dateStr, d1);
                        newDate = ld.atStartOfDay();
                    } catch (Exception ex2) {
                        newDate = existing.getDate() != null ? existing.getDate() : LocalDateTime.now();
                    }
                }
            }

            BigDecimal newPrix = null;
            if (prixStr != null && !prixStr.isBlank()) {
                String p = prixStr.replace(',', '.').replaceAll("[^0-9.\\-]", "");
                newPrix = new BigDecimal(p);
            }

            // La vérification est faite avant toute mise à jour du stock. Elle annule
            // virtuellement l'ancien mouvement, puis applique le nouveau.
            verifierStockSuffisantPourModification(existing, newType, newTypeMvt, newQuantite);

            // Determine old movement effect
            boolean oldIsEntry = false;
            if (existing.getTypeMouvementStock() != null && existing.getTypeMouvementStock().getLibelle() != null) {
                String low = existing.getTypeMouvementStock().getLibelle().toLowerCase();
                if (low.contains("achat") || low.contains("entrée") || low.contains("entree") || low.contains("reapprovisionnement") || low.contains("réapprovisionnement")) {
                    oldIsEntry = true;
                }
            }

            BigDecimal oldQuantite = existing.getQuantite() == null ? BigDecimal.ZERO : existing.getQuantite();

            // adjust old stock (subtract old effect)
            com.famille.poussin.model.TypeNourriture oldType = existing.getTypeNourriture();
            if (oldType != null) {
                com.famille.poussin.model.StockNourriture oldStock = null;
                for (com.famille.poussin.model.StockNourriture s : stockNourritureService.getAll()) {
                    if (s.getTypeNourriture() != null && s.getTypeNourriture().getId() == oldType.getId()) {
                        oldStock = s; break;
                    }
                }
                if (oldStock != null) {
                    BigDecimal cur = oldStock.getQuantiteActuelle() == null ? BigDecimal.ZERO : oldStock.getQuantiteActuelle();
                    if (oldIsEntry) cur = cur.subtract(oldQuantite); else cur = cur.add(oldQuantite);
                    oldStock.setQuantiteActuelle(cur);
                    stockNourritureService.save(oldStock);
                }
            }

            // apply new movement to new stock
            boolean newIsEntry = false;
            if (newTypeMvt != null && newTypeMvt.getLibelle() != null) {
                String low = newTypeMvt.getLibelle().toLowerCase();
                if (low.contains("achat") || low.contains("entrée") || low.contains("entree") || low.contains("reapprovisionnement") || low.contains("réapprovisionnement")) {
                    newIsEntry = true;
                }
            }

            com.famille.poussin.model.StockNourriture newStock = null;
            for (com.famille.poussin.model.StockNourriture s : stockNourritureService.getAll()) {
                if (s.getTypeNourriture() != null && s.getTypeNourriture().getId() == newType.getId()) {
                    newStock = s; break;
                }
            }
            if (newStock == null) {
                newStock = new com.famille.poussin.model.StockNourriture();
                newStock.setTypeNourriture(newType);
                newStock.setQuantiteActuelle(BigDecimal.ZERO);
            }
            BigDecimal curNew = newStock.getQuantiteActuelle() == null ? BigDecimal.ZERO : newStock.getQuantiteActuelle();
            if (newIsEntry) curNew = curNew.add(newQuantite); else curNew = curNew.subtract(newQuantite);
            newStock.setQuantiteActuelle(curNew);
            stockNourritureService.save(newStock);

            // update movement entity
            existing.setTypeNourriture(newType);
            existing.setTypeMouvementStock(newTypeMvt);
            existing.setQuantite(newQuantite);
            existing.setDate(newDate);
            existing.setPrixAchat(newPrix);
            mouvementStockService.save(existing);

            redirectAttributes.addFlashAttribute("succes", "Mouvement modifié.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", "Impossible de modifier le mouvement : " + e.getMessage());
        }

        return "redirect:/stock-nourriture";
    }

    @GetMapping(value = "/mouvement/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Map<String, Object> getMouvementById(@PathVariable("id") Integer id) {
        MouvementStock m = mouvementStockService.getById(id);
        Map<String, Object> resp = new HashMap<>();
        resp.put("id", m.getId());
        if (m.getTypeNourriture() != null) resp.put("typeNourritureId", m.getTypeNourriture().getId());
        if (m.getTypeMouvementStock() != null) resp.put("typeMouvementStockId", m.getTypeMouvementStock().getId());
        resp.put("quantite", m.getQuantite());
        resp.put("prixAchat", m.getPrixAchat());
        resp.put("date", m.getDate() != null ? m.getDate().toString() : null);
        return resp;
    }

    @PostMapping("/mouvement/{id}/supprimer")
    public String supprimerMouvement(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        try {
            MouvementStock existing = mouvementStockService.getById(id);

            // determine if it was an entry
            boolean isEntry = false;
            if (existing.getTypeMouvementStock() != null && existing.getTypeMouvementStock().getLibelle() != null) {
                String low = existing.getTypeMouvementStock().getLibelle().toLowerCase();
                if (low.contains("achat") || low.contains("entrée") || low.contains("entree") || low.contains("reapprovisionnement") || low.contains("réapprovisionnement")) {
                    isEntry = true;
                }
            }

            BigDecimal q = existing.getQuantite() == null ? BigDecimal.ZERO : existing.getQuantite();

            // adjust the stock for the movement's type
            TypeNourriture t = existing.getTypeNourriture();
            if (t != null) {
                StockNourriture stock = null;
                for (StockNourriture s : stockNourritureService.getAll()) {
                    if (s.getTypeNourriture() != null && s.getTypeNourriture().getId() == t.getId()) {
                        stock = s; break;
                    }
                }
                if (stock != null) {
                    BigDecimal cur = stock.getQuantiteActuelle() == null ? BigDecimal.ZERO : stock.getQuantiteActuelle();
                    if (isEntry) cur = cur.subtract(q); else cur = cur.add(q);
                    stock.setQuantiteActuelle(cur);
                    stockNourritureService.save(stock);
                }
            }

            mouvementStockService.delete(existing);
            redirectAttributes.addFlashAttribute("succes", "Mouvement supprimé.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erreur", "Impossible de supprimer le mouvement : " + e.getMessage());
        }

        return "redirect:/stock-nourriture";
    }

    private void verifierStockSuffisantPourAjout(TypeNourriture type, TypeMouvementStock typeMvt,
            BigDecimal quantite) {
        verifierQuantitePositive(quantite);

        if (!estEntree(typeMvt) && quantiteStock(type).compareTo(quantite) < 0) {
            throw new RuntimeException("Stock insuffisant pour ce mouvement. Disponible : "
                    + quantiteStock(type) + ", demandé : " + quantite + ".");
        }
    }

    private void verifierStockSuffisantPourModification(MouvementStock ancienMouvement,
            TypeNourriture nouveauType, TypeMouvementStock nouveauTypeMvt, BigDecimal nouvelleQuantite) {
        verifierQuantitePositive(nouvelleQuantite);

        Map<Integer, BigDecimal> stocksProjetes = new HashMap<>();
        Map<Integer, TypeNourriture> types = new HashMap<>();

        ajouterVariationStock(stocksProjetes, types, ancienMouvement.getTypeNourriture(),
                variationOpposee(ancienMouvement.getTypeMouvementStock(), ancienMouvement.getQuantite()));
        ajouterVariationStock(stocksProjetes, types, nouveauType,
                estEntree(nouveauTypeMvt) ? nouvelleQuantite : nouvelleQuantite.negate());

        for (Map.Entry<Integer, BigDecimal> stockProjete : stocksProjetes.entrySet()) {
            if (stockProjete.getValue().signum() < 0) {
                TypeNourriture type = types.get(stockProjete.getKey());
                throw new RuntimeException("Stock insuffisant pour modifier ce mouvement de "
                        + (type != null ? type.getNom() : "nourriture") + ". Disponible après ajustement : "
                        + quantiteStock(type) + ".");
            }
        }
    }

    private void ajouterVariationStock(Map<Integer, BigDecimal> stocksProjetes, Map<Integer, TypeNourriture> types,
            TypeNourriture type, BigDecimal variation) {
        if (type == null || variation == null) {
            return;
        }

        int typeId = type.getId();
        types.put(typeId, type);
        BigDecimal stockCourant = stocksProjetes.containsKey(typeId)
                ? stocksProjetes.get(typeId)
                : quantiteStock(type);
        stocksProjetes.put(typeId, stockCourant.add(variation));
    }

    private BigDecimal variationOpposee(TypeMouvementStock typeMvt, BigDecimal quantite) {
        BigDecimal quantiteNormalisee = quantite != null ? quantite : BigDecimal.ZERO;
        return estEntree(typeMvt) ? quantiteNormalisee.negate() : quantiteNormalisee;
    }

    private void verifierQuantitePositive(BigDecimal quantite) {
        if (quantite == null || quantite.signum() <= 0) {
            throw new RuntimeException("La quantité doit être strictement positive.");
        }
    }

    private BigDecimal quantiteStock(TypeNourriture type) {
        if (type == null) {
            return BigDecimal.ZERO;
        }

        for (StockNourriture stock : stockNourritureService.getAll()) {
            if (stock.getTypeNourriture() != null && stock.getTypeNourriture().getId() == type.getId()) {
                return stock.getQuantiteActuelle() != null ? stock.getQuantiteActuelle() : BigDecimal.ZERO;
            }
        }
        return BigDecimal.ZERO;
    }

    private boolean estEntree(TypeMouvementStock typeMvt) {
        if (typeMvt == null || typeMvt.getLibelle() == null) {
            return false;
        }

        String libelle = typeMvt.getLibelle().toLowerCase(Locale.ROOT);
        return libelle.contains("achat") || libelle.contains("entrée") || libelle.contains("entree")
                || libelle.contains("reapprovisionnement") || libelle.contains("réapprovisionnement");
    }

}
