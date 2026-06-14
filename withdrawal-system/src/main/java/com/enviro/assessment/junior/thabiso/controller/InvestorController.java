package com.enviro.assessment.junior.thabiso.controller;

import com.enviro.assessment.junior.thabiso.dto.InvestorRequestDTO;
import com.enviro.assessment.junior.thabiso.dto.ProductRequestDTO;
import com.enviro.assessment.junior.thabiso.model.Investor;
import com.enviro.assessment.junior.thabiso.model.Product;
import com.enviro.assessment.junior.thabiso.service.InvestorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/investors")
@CrossOrigin(origins = "http://localhost:5173")
public class InvestorController {

    @Autowired
    private InvestorService investorService;

    @PostMapping
    public ResponseEntity<Investor> createInvestor(
            @Valid @RequestBody InvestorRequestDTO investorRequestDTO) {
        Investor investor = investorService.createInvestor(investorRequestDTO);
        return ResponseEntity.ok(investor);
    }

    @PostMapping("/{investorId}/products")
    public ResponseEntity<Product> addProduct(
            @PathVariable Long investorId,
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {
        Product product = investorService.addProductToInvestor(investorId, productRequestDTO);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/{investorId}")
    public ResponseEntity<Investor> getInvestor(@PathVariable Long investorId) {
        Investor investor = investorService.getInvestor(investorId);
        return ResponseEntity.ok(investor);
    }

    @GetMapping
    public ResponseEntity<java.util.List<Investor>> getAllInvestors() {
        return ResponseEntity.ok(investorService.getAllInvestors());
    }

    @PutMapping("/{investorId}")
    public ResponseEntity<Investor> updateInvestor(
            @PathVariable Long investorId,
            @Valid @RequestBody InvestorRequestDTO investorRequestDTO) {
        Investor investor = investorService.updateInvestor(investorId, investorRequestDTO);
        return ResponseEntity.ok(investor);
    }

    @DeleteMapping("/{investorId}")
    public ResponseEntity<Void> deleteInvestor(@PathVariable Long investorId) {
        investorService.deleteInvestor(investorId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{investorId}/products/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long investorId,
            @PathVariable Long productId,
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {
        Product product = investorService.updateProduct(investorId, productId, productRequestDTO);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{investorId}/products/{productId}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long investorId,
            @PathVariable Long productId) {
        investorService.deleteProduct(investorId, productId);
        return ResponseEntity.noContent().build();
    }
}