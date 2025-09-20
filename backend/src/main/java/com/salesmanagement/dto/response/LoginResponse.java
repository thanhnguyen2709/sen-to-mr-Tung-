package com.salesmanagement.dto.response;

/**
 * DTO cho login response với thông tin đầy đủ
 */
public class LoginResponse {
    private String token;
    private Integer userId;
    private Integer customerId;
    private String username;
    private String fullName;
    private String email;
    private String role;
    private String tokenType;
    private int expiresIn;
    private String message;
    
    
    public LoginResponse() {}
    
    
    public LoginResponse(String token, String username, String role, String message) {
        this.token = token;
        this.username = username;
        this.role = role;
        this.message = message;
        this.tokenType = "Bearer";
    }
    
   
    public LoginResponse(String token, Integer userId, String username, String fullName, 
                        String email, String role, String tokenType, int expiresIn) {
        this.token = token;
        this.userId = userId;
        this.customerId = null; 
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.message = "Đăng nhập thành công";
    }
    
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    
    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }
    
    public int getExpiresIn() { return expiresIn; }
    public void setExpiresIn(int expiresIn) { this.expiresIn = expiresIn; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
