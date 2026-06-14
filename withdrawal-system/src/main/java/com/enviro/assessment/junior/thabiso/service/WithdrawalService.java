package com.enviro.assessment.junior.thabiso.service;

import com.enviro.assessment.junior.thabiso.dto.WithdrawalRequestDTO;
import com.enviro.assessment.junior.thabiso.dto.WithdrawalResponseDTO;
import com.enviro.assessment.junior.thabiso.exception.BusinessRuleException;
import com.enviro.assessment.junior.thabiso.exception.ResourceNotFoundException;
import com.enviro.assessment.junior.thabiso.model.Investor;
import com.enviro.assessment.junior.thabiso.model.Product;
import com.enviro.assessment.junior.thabiso.model.WithdrawalRequest;
import com.enviro.assessment.junior.thabiso.repository.InvestorRepository;
import com.enviro.assessment.junior.thabiso.repository.ProductRepository;
import com.enviro.assessment.junior.thabiso.repository.WithdrawalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class WithdrawalService {
    
    @Autowired
    private InvestorRepository investorRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private WithdrawalRepository withdrawalRepository;
    
    public WithdrawalResponseDTO submitWithdrawal(WithdrawalRequestDTO request) {
        // Validate investor exists
        Investor investor = investorRepository.findById(request.getInvestorId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + request.getInvestorId()));
        
        // Validate product exists
        Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + request.getProductId()));
        
        // Business Rule 1: Retirement withdrawals only allowed if age > 65
        if ("RETIREMENT".equalsIgnoreCase(product.getType()) && investor.getAge() <= 65) {
            throw new BusinessRuleException(
                "Retirement withdrawals are only allowed for investors over 65. " +
                "Current age: " + investor.getAge());
        }
        
        // Business Rule 2: Withdrawal must not exceed balance
        if (request.getAmount().compareTo(product.getBalance()) > 0) {
            throw new BusinessRuleException(
                String.format("Withdrawal amount $%.2f exceeds available balance $%.2f",
                    request.getAmount(), product.getBalance()));
        }
        
        // Business Rule 3: Withdrawal must not exceed 90% of balance
        BigDecimal maxAllowed = product.getBalance().multiply(new BigDecimal("0.9"));
        if (request.getAmount().compareTo(maxAllowed) > 0) {
            throw new BusinessRuleException(
                String.format("Withdrawal amount $%.2f exceeds 90%% limit. Maximum allowed: $%.2f",
                    request.getAmount(), maxAllowed));
        }
        
        // Process withdrawal
        BigDecimal newBalance = product.getBalance().subtract(request.getAmount());
        product.setBalance(newBalance);
        productRepository.save(product);
        
        // Create withdrawal record
        WithdrawalRequest withdrawal = new WithdrawalRequest();
        withdrawal.setInvestorId(request.getInvestorId());
        withdrawal.setProductId(request.getProductId());
        withdrawal.setProductName(product.getName());
        withdrawal.setAmount(request.getAmount());
        withdrawal.setStatus("APPROVED");
        withdrawal.setNotes(request.getNotes());
        withdrawal.setTimestamp(LocalDateTime.now());
        
        WithdrawalRequest savedWithdrawal = withdrawalRepository.save(withdrawal);
        
        return new WithdrawalResponseDTO(
            savedWithdrawal.getId(),
            "APPROVED",
            "Withdrawal request submitted and approved successfully"
        );
    }
    
    public List<WithdrawalRequest> getWithdrawalHistory(Long investorId) {
        investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));
        
        return withdrawalRepository.findByInvestorIdOrderByTimestampDesc(investorId);
    }
}