package com.salesmanagement.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.salesmanagement.dto.ApiResponse;
import com.salesmanagement.dto.request.LoginRequest;
import com.salesmanagement.dto.response.LoginResponse;
import com.salesmanagement.dto.UserDto;
import com.salesmanagement.model.User;
import com.salesmanagement.service.AuthService;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

   
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        try {
            // Validate input
            if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Username không được để trống"));
            }
            
            if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Password không được để trống"));
            }

         
            LoginResponse response = authService.authenticate(request);
            
            return ResponseEntity.ok(ApiResponse.success("Đăng nhập thành công", response));
            
        } catch (Exception e) {
            return ResponseEntity.status(401)
                .body(ApiResponse.error(e.getMessage()));
        }
    }

    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Object>> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
           
            authService.logout(token);
            
            Map<String, Object> data = new HashMap<>();
            data.put("message", "Đăng xuất thành công");
            data.put("timestamp", LocalDateTime.now());
            
            return ResponseEntity.ok(ApiResponse.success("Đăng xuất thành công", data));
            
        } catch (Exception e) {
            return ResponseEntity.status(500)
                .body(ApiResponse.error("Lỗi server: " + e.getMessage()));
        }
    }

    /**
     * Validate token
     */
    @GetMapping("/validate")
    public ResponseEntity<ApiResponse<Object>> validateToken(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
            if (token == null || token.trim().isEmpty()) {
                return ResponseEntity.status(401)
                    .body(ApiResponse.error("Token không được cung cấp"));
            }
            
            
            String jwt = token.startsWith("Bearer ") ? token.substring(7) : token;
            
            boolean isValid = authService.validateToken(jwt);
            
            if (isValid) {
                Map<String, Object> data = new HashMap<>();
                data.put("valid", true);
                data.put("message", "Token hợp lệ");
                data.put("timestamp", LocalDateTime.now());
                
                return ResponseEntity.ok(ApiResponse.success("Token hợp lệ", data));
            } else {
                return ResponseEntity.status(401)
                    .body(ApiResponse.error("Token không hợp lệ"));
            }
            
        } catch (Exception e) {
            return ResponseEntity.status(401)
                .body(ApiResponse.error("Token không hợp lệ: " + e.getMessage()));
        }
    }

    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDto>> register(@RequestBody UserDto userRequest) {
        try {
            // Validate input
            if (userRequest.getUsername() == null || userRequest.getUsername().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Username không được để trống"));
            }
            
            if (userRequest.getPassword() == null || userRequest.getPassword().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Password không được để trống"));
            }
            
            if (userRequest.getFullName() == null || userRequest.getFullName().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Họ tên không được để trống"));
            }

           
            UserDto newUser = new UserDto();
            newUser.setUserId(System.currentTimeMillis()); // Demo ID
            newUser.setUsername(userRequest.getUsername());
            newUser.setFullName(userRequest.getFullName());
            newUser.setEmail(userRequest.getEmail());
            newUser.setPhone(userRequest.getPhone());
            newUser.setRole(userRequest.getRole() != null ? userRequest.getRole() : "CUSTOMER");
            newUser.setStatus("ACTIVE");
            newUser.setCreatedAt(LocalDateTime.now());
            
            return ResponseEntity.ok(ApiResponse.success("Đăng ký thành công", newUser));
            
        } catch (Exception e) {
            return ResponseEntity.status(500)
                .body(ApiResponse.error("Lỗi server: " + e.getMessage()));
        }
    }

    
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserDto>> getCurrentUser(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
            if (token == null || token.trim().isEmpty()) {
                return ResponseEntity.status(401)
                    .body(ApiResponse.error("Token không được cung cấp"));
            }
            
            
            String jwt = token.startsWith("Bearer ") ? token.substring(7) : token;
            
          
            Optional<User> userOpt = authService.getUserFromToken(jwt);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
           
                UserDto currentUser = new UserDto();
                currentUser.setUserId((long) user.getUserId());
                currentUser.setUsername(user.getUsername());
                currentUser.setFullName(user.getFullName());
                currentUser.setEmail(user.getEmail());
                currentUser.setPhone(user.getPhone());
                currentUser.setRole(user.getRole().toString());
                currentUser.setStatus(user.getStatus().toString());
                currentUser.setCreatedAt(user.getCreatedAt());
                
                return ResponseEntity.ok(ApiResponse.success("Lấy thông tin user thành công", currentUser));
            } else {
                return ResponseEntity.status(401)
                    .body(ApiResponse.error("Token không hợp lệ"));
            }
            
        } catch (Exception e) {
            return ResponseEntity.status(401)
                .body(ApiResponse.error("Lỗi xác thực: " + e.getMessage()));
        }
    }
}