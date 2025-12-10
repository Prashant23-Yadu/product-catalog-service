package com.org.phasezero_catalog_service.repository;

import com.org.phasezero_catalog_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByPartNumber(String partNumber);

    List<Product> findByPartNameContainingIgnoreCase(String name);

    List<Product> findByCategoryIgnoreCase(String category);
}