package com.devanktu.pos_system.util.mapper;

import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.payload.dto.StoreDto;

public class StoreMapper {

    public static StoreDto toDTO(Store store) {
        StoreDto storeDto = new StoreDto();
        storeDto.setId(store.getId());
        storeDto.setBrand(store.getBrand());
        storeDto.setStoreType(store.getStoreType());
        storeDto.setDescription(store.getDescription());
        storeDto.setContact(store.getContact());
        storeDto.setStatus(store.getStatus());
        storeDto.setStoreAdmin(UserMapper.toDTO(store.getStoreAdmin()));
        storeDto.setCreatedAt(store.getCreatedAt());
        storeDto.setUpdatedAt(store.getUpdatedAt());
        return storeDto;
    }

    public static Store toEntity(StoreDto storeDto, User storeAdmin) {
        Store store = new Store();
        store.setId(storeDto.getId());
        store.setBrand(storeDto.getBrand());
        store.setStoreType(storeDto.getStoreType());
        store.setDescription(storeDto.getDescription());
        store.setContact(storeDto.getContact());
        store.setStatus(storeDto.getStatus());
        store.setStoreAdmin(storeAdmin);
        store.setCreatedAt(storeDto.getCreatedAt());
        store.setUpdatedAt(storeDto.getUpdatedAt());
        return store;
    }

}
