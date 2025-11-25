package com.devanktu.pos_system.service;

import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.StoreStatus;
import com.devanktu.pos_system.payload.dto.StoreDto;
import com.devanktu.pos_system.util.exception.UserException;

import java.util.List;

public interface StoreService {

    StoreDto createStore(StoreDto storeDto, User user);

    StoreDto getStoreById(Long id) throws Exception;

    List<StoreDto> getAllStore();

    Store getStoreByAdmin() throws UserException;

    StoreDto updateStore(Long id, StoreDto storeDto) throws UserException;

    void deleteStore(Long id) throws UserException;

    StoreDto getStoreByEmployee() throws UserException;

    StoreDto moderateStore(Long id, StoreStatus status) throws Exception;

}
