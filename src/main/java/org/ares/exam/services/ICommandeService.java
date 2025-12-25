package org.ares.exam.services;

import org.ares.exam.dao.entities.Commande;
import org.ares.exam.dao.entities.LigneCommande;
import org.ares.exam.dao.entities.Product;

import java.util.List;

public interface ICommandeService {
    public Product updateProductStock(Long productId, int quantityChange);
    public Commande passerCommande(Long clientId, List<LigneCommande> lignesCommande);
    public List<Commande> getCommandesByClient(Long clientId);
}
