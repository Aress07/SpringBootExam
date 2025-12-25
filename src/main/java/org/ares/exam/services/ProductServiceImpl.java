package org.ares.exam.services;

import org.ares.exam.dao.entities.Product;
import org.ares.exam.dao.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product getProductById(Long id) {
        return  productRepository.getById(id);
    }
}
