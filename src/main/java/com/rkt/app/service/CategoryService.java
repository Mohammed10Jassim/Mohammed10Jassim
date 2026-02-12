package com.rkt.app.service;

import com.rkt.app.dto.requestDto.category.CategoryDto;

import java.util.List;

public interface CategoryService {
    void addNewCategory(CategoryDto categoryDto);

    List<?> getAllCategory();

    void updateCategory(CategoryDto categoryDto);

    void deleteCategory(long categoryId);

    Object getFilteredCategoriesForUser();
}
