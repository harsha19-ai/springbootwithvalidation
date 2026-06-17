package com.example.project2.spring2;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    public Optional<Category> CategoryById(Long id){
        return categoryRepository.findById(id);
    }
    public void deleteCategory(long id){
        categoryRepository.deleteById(id);
    }

    public Category updateCategory(Long id, Category category) {
        Category existinCategory=categoryRepository.findById(id)
        .orElseThrow(()->new RuntimeException("not foud"));
        existinCategory.setCategoryName(category.getCategoryName());
        return categoryRepository.save(existinCategory);
    }
    
}
                