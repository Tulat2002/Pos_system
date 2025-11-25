package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.StoreContact;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.StoreStatus;
import com.devanktu.pos_system.payload.dto.StoreDto;
import com.devanktu.pos_system.repository.StoreRepository;
import com.devanktu.pos_system.service.StoreService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.StoreMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final UserService userService;

    public StoreServiceImpl(StoreRepository storeRepository, UserService userService) {
        this.storeRepository = storeRepository;
        this.userService = userService;
    }

    @Override
    public StoreDto createStore(StoreDto storeDto, User user) {
        Store store = StoreMapper.toEntity(storeDto, user);
        return StoreMapper.toDTO(this.storeRepository.save(store));
    }

    @Override
    public StoreDto getStoreById(Long id) throws Exception {
        Store store = this.storeRepository.findById(id).orElseThrow(
                () -> new Exception("Store not found..."));
        return StoreMapper.toDTO(store);
    }

    @Override
    public List<StoreDto> getAllStore() {
        //return this.storeRepository.findAll();
        return this.storeRepository.findAll().stream().map(StoreMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public Store getStoreByAdmin() throws UserException {
        User admin = this.userService.getCurrentUser();
        return this.storeRepository.findByStoreAdminId(admin.getId());
    }

    @Override
    public StoreDto updateStore(Long id, StoreDto storeDto) throws UserException {
        User currentUser = this.userService.getCurrentUser();
        Store existing = this.storeRepository.findByStoreAdminId(currentUser.getId());
        if (existing == null) {
            throw new UserException("Store not found");
        }
        existing.setBrand(storeDto.getBrand());
        existing.setDescription(storeDto.getDescription());
        if (storeDto.getStoreType() != null) {
            existing.setStoreType(storeDto.getStoreType());
        }
        if (storeDto.getContact() != null) {
            StoreContact contact = StoreContact.builder()
                    .address(storeDto.getContact().getAddress())
                    .phone(storeDto.getContact().getPhone())
                    .email(storeDto.getContact().getEmail())
                    .build();
            existing.setContact(contact);
        }
        Store updateStore = this.storeRepository.save(existing);
        return StoreMapper.toDTO(updateStore);
    }

    @Override
    public void deleteStore(Long id) throws UserException {
        Store store = getStoreByAdmin();
        this.storeRepository.delete(store);
    }

    @Override
    public StoreDto getStoreByEmployee() throws UserException {
        User currentUser = this.userService.getCurrentUser();

        if (currentUser == null) {
            throw new UserException("You dont's have permission to access this store");
        }
        return StoreMapper.toDTO(currentUser.getStore());
    }

    @Override
    public StoreDto moderateStore(Long id, StoreStatus status) throws Exception {
        Store store = this.storeRepository.findById(id).orElseThrow(
                () -> new Exception("Store not found.")
        );
        store.setStatus(status);
        Store updatedStore = this.storeRepository.save(store);
        return StoreMapper.toDTO(updatedStore);
    }
}
