package com.devanktu.pos_system.service;

import com.devanktu.pos_system.payload.dto.CategoryDto;
import com.devanktu.pos_system.util.exception.UserException;

import java.util.List;

public interface CategoryService {

    CategoryDto handleCreateCategory(CategoryDto categoryDto) throws Exception;

    List<CategoryDto> getCategoriesByStore(Long storeId);

    CategoryDto handleUpdateCategory(Long id, CategoryDto categoryDto) throws Exception;

    void handleDeleteCategory(Long id) throws Exception;

}
