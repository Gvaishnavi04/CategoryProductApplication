package com.application.CategoryProduct.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.application.CategoryProduct.Repository.CategoryRepository;
import com.application.CategoryProduct.entity.Category;
@Service

public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;

    public Category create(Category category) {
      return categoryRepository.save(category);
    }
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category updateById(Long id, Category category) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        return categoryRepository.save(existing);
    }

    
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }

    
}