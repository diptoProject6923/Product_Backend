package com.dipto.product.service;

import com.dipto.product.model.Product;
import com.dipto.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) { this.productRepository = productRepository; }


    public Product save(Product p) { return productRepository.save(p); }
    public Optional<Product> findById(Long id) { return productRepository.findById(id); }
    public List<Product> findAll() { return productRepository.findAll(); }
    public void delete(Long id) { productRepository.deleteById(id); }
    public List<Product> searchByName(String name) { return productRepository.findByNameContainingIgnoreCase(name); }
    public List<Product> filterByCategory(String category) { return productRepository.findByCategory(category); }
    public List<Product> filterByPriceRange(Double min, Double max) { return productRepository.findByPriceRange(min, max); }
}
