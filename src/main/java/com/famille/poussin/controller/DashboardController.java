package com.famille.poussin.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.famille.poussin.model.TypeNourriture;
import com.famille.poussin.model.VaccinTraitement;
import com.famille.poussin.dto.CoutNourritureDTO;
import com.famille.poussin.dto.DashboardNourritureDTO;
import com.famille.poussin.service.LotService;
import com.famille.poussin.service.MouvementStockService;
import com.famille.poussin.service.TypeNourritureService;
import com.famille.poussin.service.VaccinTraitementService;
import com.famille.poussin.service.VenteService;

@Controller
public class DashboardController {
    private static final BigDecimal SEUIL_STOCK_BAS = BigDecimal.valueOf(2);
    private static final double CIRCONFERENCE_GRAPHIQUE = 339.292;
    private static final String[] COULEURS_GRAPHIQUE = {
            "var(--green)", "var(--accent)", "var(--progress)", "#7A6C98", "#A5673F", "#5C7D70" };

    @Autowired private LotService lotService;
    @Autowired private MouvementStockService mouvementStockService;
    @Autowired private TypeNourritureService typeNourritureService;
    @Autowired private VaccinTraitementService vaccinTraitementService;
    @Autowired private VenteService venteService;

    @GetMapping("/")
    public ModelAndView index() {
        int effectifInitial = lotService.totalNbInitial();
        int effectifActuel = lotService.nbPoussinReste();
        double investissementTotal = lotService.prixAchatToutLot()
                + mouvementStockService.depenseTotalNourriture()
                + vaccinTraitementService.depenseTotalVaccin();
        List<TypeNourriture> typesNourriture = typeNourritureService.getAll();
        var quantitesStock = mouvementStockService.getRemainingQuantitiesByType();
        List<TypeNourriture> stocksBas = typesNourriture.stream()
                .filter(type -> quantitesStock.getOrDefault(type.getId(), BigDecimal.ZERO).compareTo(SEUIL_STOCK_BAS) <= 0)
                .toList();
        VaccinTraitement prochainVaccin = vaccinTraitementService.getAll().stream()
                .filter(vaccin -> vaccin.getDate() != null && !vaccin.getDate().isBefore(LocalDateTime.now()))
                .min(Comparator.comparing(VaccinTraitement::getDate)).orElse(null);
        List<DashboardNourritureDTO> coutsNourriture = preparerCoutsNourriture(venteService.repartitionCoutNourriture());
        BigDecimal totalCoutNourriture = coutsNourriture.stream()
                .map(DashboardNourritureDTO::cout)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        ModelAndView mv = new ModelAndView("index");
        mv.addObject("effectifInitial", effectifInitial);
        mv.addObject("effectifActuel", effectifActuel);
        mv.addObject("investissementTotal", investissementTotal);
        mv.addObject("coutParPoussin", effectifActuel == 0 ? 0 : investissementTotal / effectifActuel);
        mv.addObject("revenuTotal", venteService.totalRevenu());
        mv.addObject("quantiteVendue", venteService.totalVendue());
        mv.addObject("prochainVaccin", prochainVaccin);
        mv.addObject("joursAvantProchainVaccin", prochainVaccin == null ? null : Math.max(0, ChronoUnit.DAYS.between(LocalDateTime.now(), prochainVaccin.getDate())));
        mv.addObject("repartitionNourriture", coutsNourriture);
        mv.addObject("totalCoutNourriture", totalCoutNourriture);
        mv.addObject("typesNourriture", typesNourriture);
        mv.addObject("quantitesStock", quantitesStock);
        mv.addObject("stocksBas", stocksBas);
        mv.addObject("stocksBasNoms", stocksBas.stream().map(TypeNourriture::getNom).reduce((a, b) -> a + ", " + b).orElse(""));
        mv.addObject("seuilStockBas", SEUIL_STOCK_BAS);
        mv.addObject("activePage", "dashboard");
        mv.addObject("titrePage", "Tableau de bord");
        return mv;
    }

    private List<DashboardNourritureDTO> preparerCoutsNourriture(List<CoutNourritureDTO> repartition) {
        double[] decalage = { 0 };
        return java.util.stream.IntStream.range(0, repartition.size()).mapToObj(index -> {
            CoutNourritureDTO cout = repartition.get(index);
            double longueur = Math.max(0, cout.getPart()) / 100 * CIRCONFERENCE_GRAPHIQUE;
            String dashArray = String.format(Locale.ROOT, "%.3f %.3f", longueur, CIRCONFERENCE_GRAPHIQUE - longueur);
            String dashOffset = String.format(Locale.ROOT, "%.3f", -decalage[0]);
            decalage[0] += longueur;
            return new DashboardNourritureDTO(cout.getType(), cout.getCout(), cout.getPart(),
                    COULEURS_GRAPHIQUE[index % COULEURS_GRAPHIQUE.length], dashArray, dashOffset);
        }).toList();
    }
}
