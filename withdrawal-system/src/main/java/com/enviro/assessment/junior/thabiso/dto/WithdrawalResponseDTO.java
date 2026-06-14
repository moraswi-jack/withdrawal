package com.enviro.assessment.junior.thabiso.dto;

public class WithdrawalResponseDTO {
    private Long withdrawalId;
    private String status;
    private String message;
    
    public WithdrawalResponseDTO(Long withdrawalId, String status, String message) {
        this.withdrawalId = withdrawalId;
        this.status = status;
        this.message = message;
    }
    
    // Getters and Setters
    public Long getWithdrawalId() { return withdrawalId; }
    public void setWithdrawalId(Long withdrawalId) { this.withdrawalId = withdrawalId; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}