package com.example.project2.spring2;
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    Category createCategory(Category category);
    List<Category>getAllCategories();
    Optional<Category>CategoryById(Long id);
    void deleteCategory(long id);
    Category updateCategory(Long id,Category category);
}

