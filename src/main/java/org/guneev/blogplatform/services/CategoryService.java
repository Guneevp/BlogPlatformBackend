package org.guneev.blogplatform.services;


import org.guneev.blogplatform.domain.entities.Category;

import java.util.List;

public interface CategoryService {
    List<Category> listCategories();
    Category createCategory(Category category);
}
