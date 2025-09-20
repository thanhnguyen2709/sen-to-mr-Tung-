package com.salesmanagement.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.salesmanagement.model.User;
import com.salesmanagement.repository.UserRepository;


@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    
    public Optional<User> getUserById(Integer userId) {
        return userRepository.findById(userId);
    }
    
    
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    
    public User createUser(User user) {
       
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Username không được để trống");
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email không được để trống");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Password không được để trống");
        }
        if (user.getFullName() == null || user.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Họ tên không được để trống");
        }
        
        
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username đã tồn tại: " + user.getUsername());
        }
        
        
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email đã tồn tại: " + user.getEmail());
        }
        
        
        user.setCreatedAt(LocalDateTime.now());
        
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
    }
    
    
    public User updateUser(Integer userId, User userUpdate) {
        User existingUser = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));
        
        
        if (userUpdate.getUsername() != null && !userUpdate.getUsername().trim().isEmpty()) {
            
            Optional<User> userWithUsername = userRepository.findByUsername(userUpdate.getUsername());
            if (userWithUsername.isPresent() && !userWithUsername.get().getUserId().equals(userId)) {
                throw new IllegalArgumentException("Username đã tồn tại: " + userUpdate.getUsername());
            }
            existingUser.setUsername(userUpdate.getUsername());
        }
        if (userUpdate.getFullName() != null && !userUpdate.getFullName().trim().isEmpty()) {
            existingUser.setFullName(userUpdate.getFullName());
        }
        if (userUpdate.getEmail() != null && !userUpdate.getEmail().trim().isEmpty()) {
            
            Optional<User> userWithEmail = userRepository.findByEmail(userUpdate.getEmail());
            if (userWithEmail.isPresent() && !userWithEmail.get().getUserId().equals(userId)) {
                throw new IllegalArgumentException("Email đã tồn tại: " + userUpdate.getEmail());
            }
            existingUser.setEmail(userUpdate.getEmail());
        }
        if (userUpdate.getPhone() != null) {
            existingUser.setPhone(userUpdate.getPhone());
        }
        if (userUpdate.getRole() != null) {
            existingUser.setRole(userUpdate.getRole());
        }
        if (userUpdate.getStatus() != null) {
            existingUser.setStatus(userUpdate.getStatus());
        }
        
        return userRepository.save(existingUser);
    }
    
    
    public void deleteUser(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("Không tìm thấy người dùng với ID: " + userId);
        }
        userRepository.deleteById(userId);
    }
    
    
    public List<User> getUsersByRole(String role) {
        try {
            User.UserRole roleEnum = User.UserRole.valueOf(role.toUpperCase());
            return userRepository.findByRole(roleEnum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Role không hợp lệ: " + role);
        }
    }
    
   
    public List<User> searchUsersByName(String name) {
        return userRepository.findByFullNameContaining(name);
    }
    
    
    public void changePassword(Integer userId, String newPassword) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));
        
        if (newPassword == null || newPassword.trim().isEmpty()) {
            throw new IllegalArgumentException("Mật khẩu mới không được để trống");
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
    
    
    public User toggleUserStatus(Integer userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));
        
        if (user.getStatus() == User.UserStatus.ACTIVE) {
            user.setStatus(User.UserStatus.INACTIVE);
        } else {
            user.setStatus(User.UserStatus.ACTIVE);
        }
        
        return userRepository.save(user);
    }

    
    
    public UserStatistics getUserStatistics() {
        long totalUsers = userRepository.count();
        long activeUsers = userRepository.countByStatus(User.UserStatus.ACTIVE);
        long inactiveUsers = userRepository.countByStatus(User.UserStatus.INACTIVE);
        long adminUsers = userRepository.countByRole(User.UserRole.ADMIN);
        long staffUsers = userRepository.countByRole(User.UserRole.STAFF);
        long customerUsers = userRepository.countByRole(User.UserRole.CUSTOMER);
        
        return new UserStatistics(totalUsers, activeUsers, inactiveUsers, 
                                adminUsers, staffUsers, customerUsers);
    }
    
    
    public static class UserStatistics {
        private long totalUsers;
        private long activeUsers;
        private long inactiveUsers;
        private long adminUsers;
        private long staffUsers;
        private long customerUsers;
        
        public UserStatistics(long totalUsers, long activeUsers, long inactiveUsers,
                            long adminUsers, long staffUsers, long customerUsers) {
            this.totalUsers = totalUsers;
            this.activeUsers = activeUsers;
            this.inactiveUsers = inactiveUsers;
            this.adminUsers = adminUsers;
            this.staffUsers = staffUsers;
            this.customerUsers = customerUsers;
        }
        
        
        public long getTotalUsers() { return totalUsers; }
        public long getActiveUsers() { return activeUsers; }
        public long getInactiveUsers() { return inactiveUsers; }
        public long getAdminUsers() { return adminUsers; }
        public long getStaffUsers() { return staffUsers; }
        public long getCustomerUsers() { return customerUsers; }
       
        public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }
        public void setActiveUsers(long activeUsers) { this.activeUsers = activeUsers; }
        public void setInactiveUsers(long inactiveUsers) { this.inactiveUsers = inactiveUsers; }
        public void setAdminUsers(long adminUsers) { this.adminUsers = adminUsers; }
        public void setStaffUsers(long staffUsers) { this.staffUsers = staffUsers; }
        public void setCustomerUsers(long customerUsers) { this.customerUsers = customerUsers; }
    }
}
