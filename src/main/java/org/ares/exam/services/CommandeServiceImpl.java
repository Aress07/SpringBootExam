package org.ares.exam.services;

import org.ares.exam.dao.entities.*;
import org.ares.exam.dao.repositories.ClientRepository;
import org.ares.exam.dao.repositories.CommandeRepository;
import org.ares.exam.dao.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeServiceImpl implements ICommandeService {
    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ClientRepository clientRepository;

    @Override
    public Product updateProductStock(Long productId, int quantityChange) {
        Product product = productRepository.getById(productId);
        product.setQuantityStock(product.getQuantityStock() - quantityChange);

        productRepository.save(product);
        return product;
    }

    @Override
    public Commande passerCommande(Long clientId, List<LigneCommande> lignesCommande) {
        Commande commande = new Commande();
        Client client = clientRepository.findById(clientId).orElse(null);
        commande.setClient(client);
        commande.setLignesCommande(lignesCommande);

        for  (LigneCommande ligneCommande : lignesCommande) {
            Product product = ligneCommande.getProduct();
            product.setQuantityStock(product.getQuantityStock() - ligneCommande.getQuantity());
            productRepository.save(product);
        }
        commande.setStatus(Status.CONFIRMED);
        commandeRepository.save(commande);
        return commande;
    }

    @Override
    public List<Commande> getCommandesByClient(Long clientId) {
        return commandeRepository.getCommandesByClient(clientId);
    }
}
