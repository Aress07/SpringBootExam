package org.ares.exam.services;

import org.ares.exam.dao.entities.Client;

public interface IClientService {
    public Client getClientById(Long id);
}
