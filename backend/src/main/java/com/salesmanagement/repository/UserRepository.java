package com.salesmanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.salesmanagement.model.User;

/**
 * Repository interface cho User entity
 * Quản lý các truy vấn database liên quan đến người dùng
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    /**
     * Tìm user theo username
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Tìm user theo email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Tìm user theo username và role
     */
    Optional<User> findByUsernameAndRole(String username, User.UserRole role);
    
    /**
     * Kiểm tra username đã tồn tại
     */
    boolean existsByUsername(String username);
    
    /**
     * Kiểm tra email đã tồn tại
     */
    boolean existsByEmail(String email);
    
    /**
     * Lấy danh sách user theo role
     */
    List<User> findByRole(User.UserRole role);
    
    /**
     * Lấy danh sách user theo trạng thái
     */
    List<User> findByStatus(User.UserStatus status);
    
    /**
     * Tìm kiếm user theo tên hoặc username
     */
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> searchByKeyword(String keyword);
    
    /**
     * Đếm số lượng user theo role
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role AND u.status = 'ACTIVE'")
    long countByRoleAndActiveStatus(User.UserRole role);
    
    /**
     * Lấy danh sách staff đang hoạt động
     */
    @Query("SELECT u FROM User u WHERE u.role = 'STAFF' AND u.status = 'ACTIVE' ORDER BY u.fullName")
    List<User> findActiveStaff();
    
    /**
     * Đếm số lượng user theo status
     */
    long countByStatus(User.UserStatus status);
    
    /**
     * Đếm số lượng user theo role
     */
    long countByRole(User.UserRole role);
    
    /**
     * Tìm user theo tên chứa keyword
     */
    List<User> findByFullNameContaining(String name);
}
