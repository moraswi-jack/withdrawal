package com.enviro.assessment.junior.thabiso.controller;

import com.enviro.assessment.junior.thabiso.dto.PortfolioDTO;
import com.enviro.assessment.junior.thabiso.service.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin(origins = "http://localhost:5173")
public class PortfolioController {
    
    @Autowired
    private PortfolioService portfolioService;
    
    @GetMapping("/{investorId}")
    public ResponseEntity<PortfolioDTO> getPortfolio(@PathVariable Long investorId) {
        PortfolioDTO portfolio = portfolioService.getPortfolio(investorId);
        return ResponseEntity.ok(portfolio);
    }
}