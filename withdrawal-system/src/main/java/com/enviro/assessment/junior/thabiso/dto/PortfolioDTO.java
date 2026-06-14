package com.enviro.assessment.junior.thabiso.dto;

import java.math.BigDecimal;
import java.util.List;

public class PortfolioDTO {
    private Long investorId;
    private String investorName;
    private Integer age;
    private String email;
    private String accountType;
    private BigDecimal totalBalance;
    private List<ProductDTO> products;
    
    // Constructors
    public PortfolioDTO() {}
    
    public PortfolioDTO(Long investorId, String investorName, Integer age, 
                       String email, String accountType, BigDecimal totalBalance, 
                       List<ProductDTO> products) {
        this.investorId = investorId;
        this.investorName = investorName;
        this.age = age;
        this.email = email;
        this.accountType = accountType;
        this.totalBalance = totalBalance;
        this.products = products;
    }
    
    // Getters and Setters
    public Long getInvestorId() { return investorId; }
    public void setInvestorId(Long investorId) { this.investorId = investorId; }
    
    public String getInvestorName() { return investorName; }
    public void setInvestorName(String investorName) { this.investorName = investorName; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    
    public BigDecimal getTotalBalance() { return totalBalance; }
    public void setTotalBalance(BigDecimal totalBalance) { this.totalBalance = totalBalance; }
    
    public List<ProductDTO> getProducts() { return products; }
    public void setProducts(List<ProductDTO> products) { this.products = products; }
    
    public static class ProductDTO {
        private Long id;
        private String name;
        private String type;
        private BigDecimal balance;
        
        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        
        public BigDecimal getBalance() { return balance; }
        public void setBalance(BigDecimal balance) { this.balance = balance; }
    }
}