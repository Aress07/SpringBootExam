package org.ares.exam.services;

import org.ares.exam.dao.entities.Product;

public interface IProductService {
    public Product getProductById(Long id);
}
