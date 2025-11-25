package com.devanktu.pos_system.util.mapper;

import com.devanktu.pos_system.domain.Category;
import com.devanktu.pos_system.payload.dto.CategoryDto;

public class CategoryMapper {

    public static CategoryDto toDTO(Category category) {
        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .storeId(category.getStore() != null ? category.getStore().getId() : null)
                .build();
    }

}
