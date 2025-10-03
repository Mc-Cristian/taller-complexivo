package com.example.TiendaApplication.repository;

import com.example.TiendaApplication.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
