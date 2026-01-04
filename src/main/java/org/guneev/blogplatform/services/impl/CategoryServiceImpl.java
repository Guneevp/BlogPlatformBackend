package org.guneev.blogplatform.services.impl;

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
}
