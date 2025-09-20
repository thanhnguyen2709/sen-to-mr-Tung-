package com.salesmanagement.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.salesmanagement.dto.request.LoginRequest;
import com.salesmanagement.dto.response.LoginResponse;
import com.salesmanagement.model.Customer;
import com.salesmanagement.model.User;
import com.salesmanagement.repository.CustomerRepository;
import com.salesmanagement.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${app.jwt.secret:mySecretKey123456789012345678901234567890}")
    private String jwtSecret;

    @Value("${app.jwt.expiration:86400000}")
    private int jwtExpirationMs;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    
    public LoginResponse authenticate(LoginRequest request) {
        try {
            System.out.println("🔐 Authenticating user: " + request.getUsername());
            
          
            Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
            if (!userOpt.isPresent()) {
                System.out.println("❌ User not found: " + request.getUsername());
                throw new RuntimeException("Tên đăng nhập không tồn tại");
            }

            User user = userOpt.get();
            
            
            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                System.out.println("❌ Invalid password for user: " + request.getUsername());
                throw new RuntimeException("Mật khẩu không chính xác");
            }

            
            if (user.getStatus() == User.UserStatus.INACTIVE) {
                System.out.println("❌ User is inactive: " + request.getUsername());
                throw new RuntimeException("Tài khoản đã bị vô hiệu hóa");
            }

            
            String token = generateToken(user);
            
            
            LoginResponse response = new LoginResponse(
                token,
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().toString(),
                "Bearer",
                jwtExpirationMs
            );
            
           
            if (user.getRole() == User.UserRole.CUSTOMER) {
                Customer customer = customerRepository.findByUserUserId(user.getUserId())
                    .orElse(null);
                if (customer != null) {
                    response.setCustomerId(customer.getCustomerId());
                    System.out.println("✅ Found customerId: " + customer.getCustomerId() + " for userId: " + user.getUserId());
                }
            }
            
            System.out.println("✅ Authentication successful for user: " + request.getUsername());
            return response;

        } catch (Exception e) {
            System.err.println("❌ Authentication failed: " + e.getMessage());
            throw new RuntimeException("Đăng nhập thất bại: " + e.getMessage());
        }
    }

    
    public String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getUserId());
        claims.put("username", user.getUsername());
        claims.put("role", user.getRole().toString());
        claims.put("fullName", user.getFullName());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plus(jwtExpirationMs, ChronoUnit.MILLIS)))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            System.err.println("❌ Invalid token: " + e.getMessage());
            return false;
        }
    }

    
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    
    public Integer getUserIdFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.get("userId", Integer.class);
    }

    
    public String getRoleFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.get("role", String.class);
    }

    
    public Optional<User> getUserFromToken(String token) {
        try {
            String username = getUsernameFromToken(token);
            return userRepository.findByUsername(username);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    
    public boolean isTokenExpired(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            return claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    
    public LoginResponse refreshToken(String oldToken) {
        try {
            if (isTokenExpired(oldToken)) {
                throw new RuntimeException("Token đã hết hạn");
            }

            Optional<User> userOpt = getUserFromToken(oldToken);
            if (!userOpt.isPresent()) {
                throw new RuntimeException("User không tồn tại");
            }

            User user = userOpt.get();
            String newToken = generateToken(user);

            return new LoginResponse(
                newToken,
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().toString(),
                "Bearer",
                jwtExpirationMs
            );

        } catch (Exception e) {
            throw new RuntimeException("Không thể refresh token: " + e.getMessage());
        }
    }

    
    public void logout(String token) {
        
        System.out.println("🚪 User logged out");
    }

    
    public boolean hasRole(String token, String requiredRole) {
        try {
            String userRole = getRoleFromToken(token);
            return requiredRole.equals(userRole) || "ADMIN".equals(userRole);
        } catch (Exception e) {
            return false;
        }
    }
}