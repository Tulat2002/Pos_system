package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.payload.dto.CategoryDto;
import com.devanktu.pos_system.payload.response.ApiResponse;
import com.devanktu.pos_system.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/categories")
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto) throws Exception {
        return ResponseEntity.ok(this.categoryService.handleCreateCategory(categoryDto));
    }

    @GetMapping("/categories/store/{storeId}")
    public ResponseEntity<List<CategoryDto>> getCategoriesByStoreId(@PathVariable Long storeId) throws Exception {
        return ResponseEntity.ok(this.categoryService.getCategoriesByStore(storeId));
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto categoryDto,
                                                      @PathVariable Long id) throws Exception {
        return ResponseEntity.ok(this.categoryService.handleUpdateCategory(id, categoryDto));
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(@RequestBody CategoryDto categoryDto,
                                                      @PathVariable Long id) throws Exception {
        this.categoryService.handleDeleteCategory(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Category deleted successfully.");
        return ResponseEntity.ok(apiResponse);
    }

}
