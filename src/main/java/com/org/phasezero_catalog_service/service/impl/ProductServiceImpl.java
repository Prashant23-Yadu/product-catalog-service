package com.org.phasezero_catalog_service.service.impl;

import com.org.phasezero_catalog_service.exception.DuplicatePartNumberException;
import com.org.phasezero_catalog_service.model.Product;
import com.org.phasezero_catalog_service.repository.ProductRepository;
import com.org.phasezero_catalog_service.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public Product addProduct(Product product) {

        // required field validations
        if (product.getPartNumber() == null || product.getPartNumber().isEmpty())
            throw new IllegalArgumentException("partNumber is required");

        if (product.getPartName() == null || product.getPartName().isEmpty())
            throw new IllegalArgumentException("partName is required");

        if (product.getCategory() == null || product.getCategory().isEmpty())
            throw new IllegalArgumentException("category is required");

        // value validations
        if (product.getPrice() < 0)
            throw new IllegalArgumentException("price cannot be negative");

        if (product.getStock() < 0)
            throw new IllegalArgumentException("stock cannot be negative");

        // duplicate validation
        if (repo.existsByPartNumber(product.getPartNumber())) {
            throw new DuplicatePartNumberException("Product partNumber already exists");
        }

        return repo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public List<Product> searchByName(String name) {
        return repo.findByPartNameContainingIgnoreCase(name);
    }

    @Override
    public List<Product> filterByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<Product> sortByPrice() {
        List<Product> list = repo.findAll();
        list.sort(Comparator.comparing(Product::getPrice));
        return list;
    }

    @Override
    public double getTotalInventoryValue() {
        return repo.findAll()
                .stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
    }
}
