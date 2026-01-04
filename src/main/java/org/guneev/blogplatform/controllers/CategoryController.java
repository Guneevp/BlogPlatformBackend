package org.guneev.blogplatform.controllers;


import lombok.RequiredArgsConstructor;
import org.guneev.blogplatform.domain.dtos.CategoryDto;
import org.guneev.blogplatform.domain.entities.Category;
import org.guneev.blogplatform.mappers.CategoryMapper;
import org.guneev.blogplatform.services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/categories")
@RequiredArgsConstructor
public class CategoryController  {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategories() {
        List<CategoryDto> categories = categoryService.listCategories().stream().map(category -> categoryMapper.toDto(category)).toList();
        return ResponseEntity.ok(categories);
    }

}
