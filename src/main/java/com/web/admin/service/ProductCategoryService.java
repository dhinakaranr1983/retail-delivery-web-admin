package com.web.admin.service;

import com.web.admin.entity.ProductCategory;
import com.web.admin.repository.ProductCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductCategoryService implements IProductCategoryService {

    private final ProductCategoryRepository categoryRepository;

    @Autowired
    public ProductCategoryService(ProductCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductCategory save(ProductCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public Optional<ProductCategory> getById(Long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public List<ProductCategory> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public ProductCategory update(ProductCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
