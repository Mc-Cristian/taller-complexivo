package com.example.TiendaApplication.repository;

import com.example.TiendaApplication.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
