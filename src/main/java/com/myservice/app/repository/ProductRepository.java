package com.myservice.app.repository;

import com.myservice.app.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// JpaRepository provides all basic CRUD methods (save, findAll, findById, deleteById, etc.)
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Spring will automatically implement this interface at runtime.
    // You can also define custom finder methods here, like:
    // List<Product> findByName(String name);
}
