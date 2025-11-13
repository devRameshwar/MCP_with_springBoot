package com.ordermanagment.repository;

import com.ordermanagment.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Fetch a single product by name
    @Query(value = "SELECT * FROM product WHERE product_name = ?1 AND deleted = false", nativeQuery = true)
    Optional<Product> findByName(String productName);

    // Fetch all non-deleted products
    @Query(value = "SELECT * FROM product WHERE deleted = false", nativeQuery = true)
    List<Product> allProduct();

    // Fetch products by category
    @Query(value = "SELECT * FROM product WHERE deleted = false AND category = ?1", nativeQuery = true)
    List<Product> findProductByCategory(String category);

}
