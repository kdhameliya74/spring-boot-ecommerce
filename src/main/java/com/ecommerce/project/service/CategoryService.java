package com.ecommerce.project.service;

import com.ecommerce.project.dto.category.request.CategoryDTO;
import com.ecommerce.project.dto.category.response.CategoryResponse;

public interface CategoryService {
    CategoryResponse getCategoryList(Integer pageNumber, Integer pageSize, String sortBy, String orderBy);

    CategoryDTO createCategory(CategoryDTO categoryCreateRequest);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, long categoryId);
}
