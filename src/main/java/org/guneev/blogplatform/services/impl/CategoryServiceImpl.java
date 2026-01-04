package org.guneev.blogplatform.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.guneev.blogplatform.domain.entities.Category;
import org.guneev.blogplatform.repositories.CategoryRepository;
import org.guneev.blogplatform.services.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount();
    }

    @Override
    @Transactional
    public Category createCategory(Category category) {
        if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
            throw new IllegalArgumentException("Category with name " + category.getName() + " already exists");
        }
        return categoryRepository.save(category);
    }
}
