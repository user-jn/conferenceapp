package com.pluralsight.conferenceapp.repository;


import com.pluralsight.conferenceapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.math.BigDecimal;

// handles database operations for products
@Repository

public interface ProductRepository
    extends JpaRepository<Product, Long> {

    // adding methods

    // find products by category
    List<Product> findByCategoryIgnoreCase(String category);

    // find products by partial name
    List<Product> findByNameContainingIgnoreCase(String name);

    // find products above a certain price
    List<Product> findByPriceGreaterThan(BigDecimal price);

    // find products within a price range
    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);


}
