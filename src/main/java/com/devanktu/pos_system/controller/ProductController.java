package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.payload.dto.ProductDto;
import com.devanktu.pos_system.payload.response.ApiResponse;
import com.devanktu.pos_system.service.ProductService;
import com.devanktu.pos_system.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    private final ProductService productService;
    private final UserService userService;

    public ProductController(ProductService productService, UserService userService) {
        this.productService = productService;
        this.userService = userService;
    }

    @PostMapping("/products")
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto,
                                                    @RequestHeader("Authorization") String jwt) throws Exception {
        User user = this.userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(this.productService.handleCreateProduct(productDto, user));
    }

    @GetMapping("/products/store/{storeId}")
    public ResponseEntity<List<ProductDto>> getByStoreId(@PathVariable Long storeId,
                                                         @RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(this.productService.getProductsByStoreId(storeId));
    }

    @GetMapping("/products/store/{storeId}/search")
    public ResponseEntity<List<ProductDto>> searchByKeyword(@PathVariable Long storeId,
                                                            @RequestParam String keyword,
                                                            @RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(this.productService.searchByKeyword(storeId, keyword));
    }

    @PatchMapping("/products/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id,
                                                    @RequestBody ProductDto productDto,
                                                    @RequestHeader("Authorization") String jwt) throws Exception {
        User user = this.userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(this.productService.handleUpdateProduct(id, productDto, user));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long id,
                                                     @RequestHeader("Authorization") String jwt) throws Exception {
        User user = this.userService.getUserFromJwtToken(jwt);
        this.productService.handleDeleteProduct(id, user);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Product deleted successfully.");
        return ResponseEntity.ok(apiResponse);
    }

}
