package com.dipto.product.controller;

import com.dipto.product.model.Product;
import com.dipto.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }


    @GetMapping
    public List<Product> all(@RequestParam(required = false) String category,
                             @RequestParam(required = false) String name,
                             @RequestParam(required = false) Double minPrice,
                             @RequestParam(required = false) Double maxPrice) {
        if (name != null) return productService.searchByName(name);
        if (category != null) return productService.filterByCategory(category);
        if (minPrice != null && maxPrice != null) return productService.filterByPriceRange(minPrice, maxPrice);
        return productService.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Product> getOne(@PathVariable Long id) {
        return productService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping
    public Product create(@RequestBody Product product) { return productService.save(product); }


    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product payload) {
        return productService.findById(id).map(p -> {
            p.setName(payload.getName()); p.setPrice(payload.getPrice()); p.setCategory(payload.getCategory()); p.setStockQuantity(payload.getStockQuantity());
            return ResponseEntity.ok(productService.save(p));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
