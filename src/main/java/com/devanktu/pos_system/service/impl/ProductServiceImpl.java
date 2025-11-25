package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Category;
import com.devanktu.pos_system.domain.Product;
import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.UserRole;
import com.devanktu.pos_system.payload.dto.ProductDto;
import com.devanktu.pos_system.repository.CategoryRepository;
import com.devanktu.pos_system.repository.ProductRepository;
import com.devanktu.pos_system.repository.StoreRepository;
import com.devanktu.pos_system.service.ProductService;
import com.devanktu.pos_system.util.mapper.ProductMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final StoreRepository storeRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, StoreRepository storeRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.storeRepository = storeRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductDto handleCreateProduct(ProductDto productDto, User user) throws Exception {
        Store store = this.storeRepository.findById(productDto.getStoreId()).orElseThrow(
                () -> new Exception("Store not found.")
        );
        Category category = this.categoryRepository.findById(productDto.getCategoryId()).orElseThrow(
                () -> new Exception("Category not found.")
        );
        Product product = ProductMapper.toEntity(productDto, store, category);
        Product savedProduct = this.productRepository.save(product);
        return ProductMapper.toDTO(savedProduct);
    }

    @Override
    public ProductDto handleUpdateProduct(Long id, ProductDto productDto, User user) throws Exception {
        Product product = this.productRepository.findById(id).orElseThrow(
                () -> new Exception("Product not found.")
        );

        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setSku(productDto.getSku());
        product.setImage(productDto.getImage());
        product.setMrp(productDto.getMrp());
        product.setSellingPrice(productDto.getSellingPrice());
        product.setBrand(productDto.getBrand());
        product.setUpdatedAt(Instant.now());

        if (productDto.getCategoryId() != null) {
            Category category = this.categoryRepository.findById(productDto.getCategoryId()).orElseThrow(
                    () -> new Exception("Category not found.")
            );
            product.setCategory(category);
        }

        Product savedProduct = this.productRepository.save(product);
        return ProductMapper.toDTO(savedProduct);
    }

    @Override
    public void handleDeleteProduct(Long id, User user) throws Exception {
        Product product = this.productRepository.findById(id).orElseThrow(
                () -> new Exception("Product not found.")
        );
        this.productRepository.delete(product);
    }

    @Override
    public List<ProductDto> getProductsByStoreId(Long storeId) {
        List<Product> products = this.productRepository.findByStoreId(storeId);
        return products.stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> searchByKeyword(Long storeId, String keyword) {
        List<Product> products = this.productRepository.searchByKeyword(storeId, keyword);
        return products.stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }
}
