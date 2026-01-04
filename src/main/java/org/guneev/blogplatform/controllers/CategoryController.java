package org.guneev.blogplatform.controllers;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.guneev.blogplatform.domain.dtos.CategoryDto;
import org.guneev.blogplatform.domain.dtos.CreateCategoryRequest;
import org.guneev.blogplatform.domain.entities.Category;
import org.guneev.blogplatform.mappers.CategoryMapper;
import org.guneev.blogplatform.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController  {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategories() {
        List<CategoryDto> categories = categoryService.listCategories().stream().map(category -> categoryMapper.toDto(category)).toList();
        return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CreateCategoryRequest createCategoryRequest) {
        Category toCreate =  categoryMapper.toEntity(createCategoryRequest);
        Category createdCategory = categoryService.createCategory(toCreate);
        return new ResponseEntity<>(
                categoryMapper.toDto(createdCategory),
                HttpStatus.CREATED);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

}
