package com.devanktu.pos_system.service;

import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.payload.dto.ProductDto;

import java.util.List;

public interface ProductService {

    ProductDto handleCreateProduct(ProductDto productDto, User user) throws Exception;

    ProductDto handleUpdateProduct(Long id, ProductDto productDto, User user) throws Exception;

    void handleDeleteProduct(Long id, User user) throws Exception;

    List<ProductDto> getProductsByStoreId(Long storeId);

    List<ProductDto> searchByKeyword(Long storeId, String keyword);

}
