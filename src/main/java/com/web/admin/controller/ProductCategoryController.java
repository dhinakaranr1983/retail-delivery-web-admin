package com.web.admin.controller;

import com.web.admin.dto.ProductCategoryDTO;
import com.web.admin.entity.ProductCategory;
import com.web.admin.service.IProductCategoryService;
import com.web.admin.util.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/product-categories")
public class ProductCategoryController {

    @Autowired
    private IProductCategoryService productCategoryService;

    @GetMapping
    public ResponseEntity<List<ProductCategoryDTO>> getAll() {
        List<ProductCategory> categories = productCategoryService.getAll();
        List<ProductCategoryDTO> dtos = categories.stream()
                .map(MapperUtils::toProductCategoryDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/createOrUpdateProductCategoryDetails")
    public ResponseEntity<ProductCategoryDTO> createOrUpdateProductCategoryDetails(@RequestBody ProductCategoryDTO dto) {
        ProductCategory entity = MapperUtils.toProductCategoryEntity(dto);
        ProductCategory saved = productCategoryService.save(entity);
        return ResponseEntity.ok(MapperUtils.toProductCategoryDTO(saved));
    }
}
