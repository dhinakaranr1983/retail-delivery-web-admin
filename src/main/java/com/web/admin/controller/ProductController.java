package com.web.admin.controller;

import com.web.admin.dto.ProductDTO;
import com.web.admin.entity.Product;
import com.web.admin.service.IProductService;
import com.web.admin.util.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAll() {
        List<Product> products = productService.getAll();
        List<ProductDTO> dtos = products.stream().map(MapperUtils::toProductDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductDTO>> getByCategory(@PathVariable("categoryId") Long categoryId) {
        List<Product> products = productService.getByCategoryId(categoryId);
        List<ProductDTO> dtos = products.stream().map(MapperUtils::toProductDTO).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/createOrUpdateProductDetails")
    public ResponseEntity<ProductDTO> createOrUpdate(@RequestBody ProductDTO productDTO) {
        Product entity = MapperUtils.toProductEntity(productDTO);
        Product saved =productService.save(entity);
        return ResponseEntity.ok(MapperUtils.toProductDTO(saved));
    }
}
