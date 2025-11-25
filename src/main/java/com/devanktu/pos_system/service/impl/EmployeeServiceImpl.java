package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Branch;
import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.UserRole;
import com.devanktu.pos_system.payload.dto.UserDto;
import com.devanktu.pos_system.repository.BranchRepository;
import com.devanktu.pos_system.repository.StoreRepository;
import com.devanktu.pos_system.repository.UserRepository;
import com.devanktu.pos_system.service.EmployeeService;
import com.devanktu.pos_system.util.mapper.UserMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final StoreRepository storeRepository;
    private final BranchRepository branchRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public EmployeeServiceImpl(StoreRepository storeRepository, BranchRepository branchRepository,
                               PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.storeRepository = storeRepository;
        this.branchRepository = branchRepository;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Override
    public UserDto createStoreEmployee(UserDto employee, Long storeId) throws Exception {
        Store store = this.storeRepository.findById(storeId).orElseThrow(
                () -> new Exception("Store not found")
        );
        Branch branch = null;

        if (employee.getRole() == UserRole.ROLE_BRANCH_MANAGER){
            if (employee.getBranchId() == null){
                throw new Exception("Branch id is required to create branch manager");
            }
            branch = this.branchRepository.findById(employee.getBranchId()).orElseThrow(
                    () -> new Exception("Branch not found")
            );
        }
        User user = UserMapper.toEntity(employee);
        user.setStore(store);
        user.setBranch(branch);
        user.setPassword(passwordEncoder.encode(employee.getPassword()));

        User savedEmployee = this.userRepository.save(user);
        if (employee.getRole() == UserRole.ROLE_BRANCH_MANAGER && branch != null){
            branch.setManager(savedEmployee);
            this.branchRepository.save(branch);
        }
        return UserMapper.toDTO(savedEmployee);
    }

    @Override
    public UserDto createBranchEmployee(UserDto employee, Long branchId) throws Exception {
        Branch branch = this.branchRepository.findById(branchId).orElseThrow(
                () -> new Exception("Branch not found")
        );
        //ADMIN
        if (employee.getRole() == UserRole.ROLE_BRANCH_CASHIER || employee.getRole() == UserRole.ROLE_BRANCH_MANAGER){
            User user = UserMapper.toEntity(employee);
            user.setBranch(branch);
            user.setPassword(passwordEncoder.encode(employee.getPassword()));
            return UserMapper.toDTO(this.userRepository.save(user));
        }
        throw new Exception("Branch role not supported");
    }

    @Override
    public User updateEmployee(Long employeeId, UserDto employeeDetails) throws Exception {
        User existingEmployee = this.userRepository.findById(employeeId).orElseThrow(
                () -> new Exception("Employee not exist with given id.")
        );
        Branch branch = this.branchRepository.findById(employeeDetails.getBranchId())
                .orElseThrow(() -> new  Exception("Branch not found."));
        existingEmployee.setEmail(employeeDetails.getEmail());
        existingEmployee.setFullName(employeeDetails.getFullName());
        existingEmployee.setPassword(employeeDetails.getPassword());
        existingEmployee.setRole(employeeDetails.getRole());
        existingEmployee.setBranch(branch);
        return this.userRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long employeeId) throws Exception {
        User employee = this.userRepository.findById(employeeId).orElseThrow(
                () -> new Exception("Employee not found.")
        );
        this.userRepository.delete(employee);
    }

    @Override
    public List<UserDto> findStoreEmployees(Long storeId, UserRole role) throws Exception {
        Store store = this.storeRepository.findById(storeId).orElseThrow(
                () -> new Exception("Store not found.")
        );
        return this.userRepository.findByStore(store)
                .stream().filter(user -> role == null || user.getRole() == role)
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserDto> findBranchEmployees(Long branchId, UserRole role) throws Exception {
        Branch branch = this.branchRepository.findById(branchId).orElseThrow(
                () -> new Exception("Branch not found")
        );
        return this.userRepository.findByBranchId(branchId)
                .stream().filter(user -> role == null || user.getRole() == role)
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }
}
