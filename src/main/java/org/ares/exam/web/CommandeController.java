package org.ares.exam.web;

import org.ares.exam.dao.entities.*;
import org.ares.exam.services.CommandeServiceImpl;
import org.ares.exam.services.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CommandeController {
    @Autowired
    private CommandeServiceImpl commandeService;

    @Autowired
    private ProductServiceImpl productServiceImpl;

    @PostMapping("/commandes/nouvelle/{clientId}")
    public String passerCommande(@PathVariable Long clientId,
                                 @RequestParam("productsId") List<Long> productIds,
                                 @RequestParam("quantities") List<Integer> quantities) {

        List<LigneCommande> ligneCommandes = new ArrayList<>();

        int i = 0;
        for (Long productId : productIds) {
            Product product = productServiceImpl.getProductById(productId);
            LigneCommande ligneCommande = new LigneCommande();
            ligneCommande.setProduct(product);
            ligneCommande.setQuantity(quantities.get(i++));
            ligneCommandes.add(ligneCommande);
        }

        commandeService.passerCommande(clientId, ligneCommandes);
        return "historiqueCommandesClient";
    }

    @GetMapping("/clients/{clientId}/commandes")
    public String ClientCommandesHistorique(Model model, @PathVariable Long clientId) {
        List<Commande> commandes = commandeService.getCommandesByClient(clientId);
        model.addAttribute("historiqueCommandesClient", commandes);
        return "historiqueCommandesClient";
    }
}

