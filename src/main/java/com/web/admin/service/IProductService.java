package com.web.admin.service;

import com.web.admin.entity.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {
    Product save(Product product);
    Optional<Product> getById(Long id);
    List<Product> getAll();
    List<Product> getByCategoryId(Long idProductCategory);
    Product update(Product product);
    void delete(Long id);
}
