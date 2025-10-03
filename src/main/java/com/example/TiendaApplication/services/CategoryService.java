package com.example.TiendaApplication.services;

import com.example.TiendaApplication.models.Category;
import com.example.TiendaApplication.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();  //lista de categorías
    }
}