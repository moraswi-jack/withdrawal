package com.enviro.assessment.junior.thabiso.controller;

import com.enviro.assessment.junior.thabiso.dto.WithdrawalRequestDTO;
import com.enviro.assessment.junior.thabiso.dto.WithdrawalResponseDTO;
import com.enviro.assessment.junior.thabiso.model.WithdrawalRequest;
import com.enviro.assessment.junior.thabiso.service.WithdrawalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/withdrawals")
@CrossOrigin(origins = "http://localhost:5173")
public class WithdrawalController {
    
    @Autowired
    private WithdrawalService withdrawalService;
    
    @PostMapping
    public ResponseEntity<WithdrawalResponseDTO> submitWithdrawal(
            @Valid @RequestBody WithdrawalRequestDTO request) {
        WithdrawalResponseDTO response = withdrawalService.submitWithdrawal(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{investorId}")
    public ResponseEntity<List<WithdrawalRequest>> getWithdrawalHistory(
            @PathVariable Long investorId) {
        List<WithdrawalRequest> history = withdrawalService.getWithdrawalHistory(investorId);
        return ResponseEntity.ok(history);
    }
}