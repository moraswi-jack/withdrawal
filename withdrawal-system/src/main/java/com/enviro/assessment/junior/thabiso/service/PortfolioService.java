package com.enviro.assessment.junior.thabiso.service;

import com.enviro.assessment.junior.thabiso.dto.PortfolioDTO;
import com.enviro.assessment.junior.thabiso.exception.ResourceNotFoundException;
import com.enviro.assessment.junior.thabiso.model.Investor;
import com.enviro.assessment.junior.thabiso.model.Product;
import com.enviro.assessment.junior.thabiso.repository.InvestorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional
public class PortfolioService {
    
    @Autowired
    private InvestorRepository investorRepository;
    
    public PortfolioDTO getPortfolio(Long investorId) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));
        
        PortfolioDTO portfolioDTO = new PortfolioDTO();
        portfolioDTO.setInvestorId(investor.getId());
        portfolioDTO.setInvestorName(investor.getName());
        portfolioDTO.setAge(investor.getAge());
        portfolioDTO.setEmail(investor.getEmail());
        portfolioDTO.setAccountType(investor.getAccountType());
        portfolioDTO.setTotalBalance(investor.getTotalBalance());
        
        portfolioDTO.setProducts(investor.getProducts().stream()
            .map(this::convertToProductDTO)
            .collect(Collectors.toList()));
        
        return portfolioDTO;
    }
    
    private PortfolioDTO.ProductDTO convertToProductDTO(Product product) {
        PortfolioDTO.ProductDTO productDTO = new PortfolioDTO.ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setType(product.getType());
        productDTO.setBalance(product.getBalance());
        return productDTO;
    }
}