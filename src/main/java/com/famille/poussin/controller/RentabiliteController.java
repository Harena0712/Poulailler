package com.famille.poussin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.famille.poussin.service.LotService;
import com.famille.poussin.service.MouvementStockService;
import com.famille.poussin.service.VaccinTraitementService;
import com.famille.poussin.service.VenteService;
import com.famille.poussin.dto.CoutNourritureDTO;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;

@Controller
public class RentabiliteController {

    @Autowired
    private LotService lotService;

    @Autowired
    private MouvementStockService mouvementStockService;

    @Autowired
    private VaccinTraitementService vaccinTraitementService;

    @Autowired
    private VenteService venteService;

    @GetMapping("/rentabilite")
    public ModelAndView index() {
        ModelAndView mv = new ModelAndView("rentabilite/index");

        double achatPoussins = lotService.prixAchatToutLot();
        double coutNourriture = mouvementStockService.depenseTotalNourriture();
        double coutVaccin = vaccinTraitementService.depenseTotalVaccin();
        int nbPoussinReste = lotService.nbPoussinReste();

        double totalInvestissement = achatPoussins + coutNourriture + coutVaccin;
        double coutParPoussin = mouvementStockService.argentDepenserPoussin();

        mv.addObject("achatPoussins", achatPoussins);
        mv.addObject("coutNourriture", coutNourriture);
        mv.addObject("coutVaccin", coutVaccin);
        mv.addObject("nbPoussinReste", nbPoussinReste);
        mv.addObject("totalInvestissement", totalInvestissement);
        mv.addObject("coutParPoussin", coutParPoussin);
        mv.addObject("activePage", "rentabilite");

        NumberFormat nf = NumberFormat.getInstance(new Locale("fr", "FR"));
        mv.addObject("achatPoussinsFmt", nf.format(Math.round(achatPoussins)));
        mv.addObject("coutNourritureFmt", nf.format(Math.round(coutNourriture)));
        mv.addObject("coutVaccinFmt", nf.format(Math.round(coutVaccin)));
        mv.addObject("coutParPoussinFmt", nf.format(Math.round(coutParPoussin)));
        mv.addObject("totalInvestissementFmt", nf.format(Math.round(totalInvestissement)));

        // build repartition table data (formatted strings) and total quantity
        List<CoutNourritureDTO> repart = venteService.repartitionCoutNourriture();
        List<Map<String, String>> repartFmt = new ArrayList<>();
        BigDecimal totalQuantite = BigDecimal.ZERO;
        for (CoutNourritureDTO d : repart) {
            Map<String, String> m = new HashMap<>();
            m.put("type", d.getType() != null ? d.getType() : "—");
            if (d.getQuantite() != null) {
                totalQuantite = totalQuantite.add(d.getQuantite());
            }
            String qFmt = d.getQuantite() != null ? nf.format(d.getQuantite()) + " kg" : "0 kg";
            String cFmt = d.getCout() != null ? nf.format(d.getCout()) + " Ar" : "0 Ar";
            String pFmt = String.format("%.1f %%", d.getPart());
            m.put("quantiteFmt", qFmt);
            m.put("coutFmt", cFmt);
            m.put("partFmt", pFmt);
            repartFmt.add(m);
        }
        mv.addObject("repartition", repartFmt);
        mv.addObject("totalQuantiteFmt", nf.format(totalQuantite) + " kg");

        return mv;
    }

}
