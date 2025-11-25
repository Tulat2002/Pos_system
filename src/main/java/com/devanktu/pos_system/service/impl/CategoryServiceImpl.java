package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Category;
import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.UserRole;
import com.devanktu.pos_system.payload.dto.CategoryDto;
import com.devanktu.pos_system.repository.CategoryRepository;
import com.devanktu.pos_system.repository.StoreRepository;
import com.devanktu.pos_system.service.CategoryService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.CategoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserService userService;
    private final StoreRepository storeRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository, UserService userService, StoreRepository storeRepository) {
        this.categoryRepository = categoryRepository;
        this.userService = userService;
        this.storeRepository = storeRepository;
    }

    @Override
    public CategoryDto handleCreateCategory(CategoryDto categoryDto) throws Exception {
        User user = this.userService.getCurrentUser();
        Store store = this.storeRepository.findById(categoryDto.getStoreId()).orElseThrow(
                () -> new UserException("Store not found.")
        );
        Category category = Category.builder()
                .store(store)
                .name(categoryDto.getName())
                .build();
        checkAuthority(user, category.getStore());
        return CategoryMapper.toDTO(this.categoryRepository.save(category));
    }

    @Override
    public List<CategoryDto> getCategoriesByStore(Long storeId) {
        List<Category> categories = this.categoryRepository.findByStoreId(storeId);
        return categories.stream().map(CategoryMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public CategoryDto handleUpdateCategory(Long id, CategoryDto categoryDto) throws Exception {
        Category category = this.categoryRepository.findById(id).orElseThrow(
                () -> new Exception("Category is not exist.")
        );
        User user = this.userService.getCurrentUser();

        category.setName(categoryDto.getName());

        checkAuthority(user, category.getStore());
        return CategoryMapper.toDTO(this.categoryRepository.save(category));
    }

    @Override
    public void handleDeleteCategory(Long id) throws Exception {
        Category category = this.categoryRepository.findById(id).orElseThrow(
                () -> new Exception("Category is not exist.")
        );
        User user = this.userService.getCurrentUser();
        checkAuthority(user, category.getStore());
        this.categoryRepository.delete(category);
    }

    private void checkAuthority(User user, Store store) throws Exception {
        boolean isAdmin = user.getRole().equals(UserRole.ROLE_STORE_ADMIN);
        boolean isManager = user.getRole().equals(UserRole.ROLE_STORE_MANAGER);
        boolean isSameStore = user.equals(store.getStoreAdmin());
        if (!(isAdmin && isSameStore) && !isManager) {
            throw new Exception("You dont have permission to manager this category");
        }
    }
}
