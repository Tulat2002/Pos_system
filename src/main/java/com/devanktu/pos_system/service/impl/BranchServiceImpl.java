package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Branch;
import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.payload.dto.BranchDto;
import com.devanktu.pos_system.repository.BranchRepository;
import com.devanktu.pos_system.repository.StoreRepository;
import com.devanktu.pos_system.service.BranchService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.BranchMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final StoreRepository storeRepository;
    private final UserService userService;

    public BranchServiceImpl(BranchRepository branchRepository, StoreRepository storeRepository, UserService userService) {
        this.branchRepository = branchRepository;
        this.storeRepository = storeRepository;
        this.userService = userService;
    }

    @Override
    public BranchDto createBranch(BranchDto branchDto) throws UserException {
        User currentUser = this.userService.getCurrentUser();
        Store store = this.storeRepository.findByStoreAdminId(currentUser.getId());
        Branch branch = BranchMapper.toEntity(branchDto, store);
        Branch savedBranch = this.branchRepository.save(branch);
        return BranchMapper.toDTO(savedBranch);
    }

    @Override
    public BranchDto updateBranch(Long id, BranchDto branchDto) throws Exception {
        Branch existing = this.branchRepository.findById(id).orElseThrow(
                () -> new Exception("Branch not found.")
        );
        existing.setName(branchDto.getName());
        existing.setWorkingDays(branchDto.getWorkingDays());
        existing.setEmail(branchDto.getEmail());
        existing.setPhone(branchDto.getPhone());
        existing.setAddress(branchDto.getAddress());
        existing.setOpenTime(branchDto.getOpenTime());
        existing.setCloseTime(branchDto.getCloseTime());
        existing.setUpdatedAt(Instant.now());

        Branch updatedBranch = this.branchRepository.save(existing);
        return BranchMapper.toDTO(updatedBranch);
    }

    @Override
    public void deleteBranch(Long id) throws Exception {
        Branch existing = this.branchRepository.findById(id).orElseThrow(
                () -> new Exception("Branch not found.")
        );
        this.branchRepository.delete(existing);
    }

    @Override
    public List<BranchDto> getAllBranchesByStoreId(Long storeId) {
        List<Branch> branches = this.branchRepository.findByStoreId(storeId);
        return branches.stream().map(BranchMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public BranchDto getBranchById(Long id) throws Exception {
        Branch existing = this.branchRepository.findById(id).orElseThrow(
                () -> new Exception("Branch not exist.")
        );
        return BranchMapper.toDTO(existing);
    }
}
