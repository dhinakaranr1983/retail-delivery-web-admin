package com.web.admin.service;

import com.web.admin.entity.ProductCategory;

import java.util.List;
import java.util.Optional;

public interface IProductCategoryService {
    ProductCategory save(ProductCategory category);
    Optional<ProductCategory> getById(Long id);
    List<ProductCategory> getAll();
    ProductCategory update(ProductCategory category);
    void delete(Long id);
}
