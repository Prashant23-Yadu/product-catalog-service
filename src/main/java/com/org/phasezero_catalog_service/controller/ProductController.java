package com.org.phasezero_catalog_service.controller;

import com.org.phasezero_catalog_service.model.Product;
import com.org.phasezero_catalog_service.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return service.filterByCategory(category);
    }

    @GetMapping("/sort/price")
    public List<Product> sortByPrice() {
        return service.sortByPrice();
    }

    @GetMapping("/inventory/value")
    public double totalValue() {
        return service.getTotalInventoryValue();
    }
}
