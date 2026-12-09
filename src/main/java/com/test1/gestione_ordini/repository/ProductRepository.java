package com.test1.gestione_ordini.repository;


import com.test1.gestione_ordini.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}