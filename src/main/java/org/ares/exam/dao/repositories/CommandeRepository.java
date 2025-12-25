package org.ares.exam.dao.repositories;

import org.ares.exam.dao.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> getCommandesByClient(Long clientId);
}
