package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Branch;
import com.devanktu.pos_system.domain.Inventory;
import com.devanktu.pos_system.domain.Product;
import com.devanktu.pos_system.payload.dto.InventoryDto;
import com.devanktu.pos_system.repository.BranchRepository;
import com.devanktu.pos_system.repository.InventoryRepository;
import com.devanktu.pos_system.repository.ProductRepository;
import com.devanktu.pos_system.service.InventoryService;
import com.devanktu.pos_system.util.mapper.InventoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository, BranchRepository branchRepository, ProductRepository productRepository) {
        this.inventoryRepository = inventoryRepository;
        this.branchRepository = branchRepository;
        this.productRepository = productRepository;
    }

    @Override
    public InventoryDto createInventory(InventoryDto inventoryDto) throws Exception {
        Branch branch = this.branchRepository.findById(inventoryDto.getBranchId()).orElseThrow(
                () -> new Exception("Branch not exist.")
        );
        Product product = this.productRepository.findById(inventoryDto.getProductId()).orElseThrow(
                () -> new Exception("Product not exist.")
        );
        Inventory inventory = InventoryMapper.toEntity(inventoryDto, branch, product);
        Inventory savedInventory = this.inventoryRepository.save(inventory);
        return InventoryMapper.toDto(savedInventory);
    }

    @Override
    public InventoryDto updateInventory(Long id, InventoryDto inventoryDto) throws Exception {
        Inventory inventory = this.inventoryRepository.findById(id).orElseThrow(
                () -> new Exception("Inventory not exist.")
        );
        inventory.setQuantity(inventoryDto.getQuantity());
        Inventory updatedInventory = this.inventoryRepository.save(inventory);
        return InventoryMapper.toDto(updatedInventory);
    }

    @Override
    public void deleteInventory(Long id) throws Exception {
        Inventory inventory = this.inventoryRepository.findById(id).orElseThrow(
                () -> new Exception("Inventory not exist.")
        );
        this.inventoryRepository.delete(inventory);
    }

    @Override
    public InventoryDto getInventoryById(Long id) throws Exception {
        Inventory inventory = this.inventoryRepository.findById(id).orElseThrow(
                () -> new Exception("Inventory not exist.")
        );
        return InventoryMapper.toDto(inventory);
    }

    @Override
    public InventoryDto getInventoryByProductIdAndBranchId(Long productId, Long branchId) {
        Inventory inventory = this.inventoryRepository.findByProductIdAndBranchId(productId, branchId);
        return InventoryMapper.toDto(inventory);
    }

    @Override
    public List<InventoryDto> getAllInventoryByBranchId(Long branchId) {
        List<Inventory> inventoryList = this.inventoryRepository.findByBranchId(branchId);
        return inventoryList.stream()
                .map(InventoryMapper::toDto)
                .collect(Collectors.toList());
    }
}
