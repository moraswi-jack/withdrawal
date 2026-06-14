package com.enviro.assessment.junior.thabiso.service;

import com.enviro.assessment.junior.thabiso.dto.InvestorRequestDTO;
import com.enviro.assessment.junior.thabiso.dto.ProductRequestDTO;
import com.enviro.assessment.junior.thabiso.exception.ResourceNotFoundException;
import com.enviro.assessment.junior.thabiso.model.Investor;
import com.enviro.assessment.junior.thabiso.model.Product;
import com.enviro.assessment.junior.thabiso.repository.InvestorRepository;
import com.enviro.assessment.junior.thabiso.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InvestorService {

    @Autowired
    private InvestorRepository investorRepository;

    @Autowired
    private ProductRepository productRepository;

    public Investor createInvestor(InvestorRequestDTO request) {
        Investor investor = new Investor();
        investor.setName(request.getName());
        investor.setEmail(request.getEmail());
        investor.setAge(request.getAge());
        investor.setAccountType(request.getAccountType());
        return investorRepository.save(investor);
    }

    public Product addProductToInvestor(Long investorId, ProductRequestDTO request) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));

        Product product = new Product();
        product.setName(request.getName());
        product.setType(request.getType());
        product.setBalance(request.getBalance());
        product.setInvestor(investor);

        Product savedProduct = productRepository.save(product);
        investor.getProducts().add(savedProduct);
        investorRepository.save(investor);

        return savedProduct;
    }

    public Investor getInvestor(Long investorId) {
        return investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));
    }

    public java.util.List<Investor> getAllInvestors() {
        return investorRepository.findAll();
    }

    public Investor updateInvestor(Long investorId, InvestorRequestDTO request) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));

        investor.setName(request.getName());
        investor.setEmail(request.getEmail());
        investor.setAge(request.getAge());
        investor.setAccountType(request.getAccountType());

        return investorRepository.save(investor);
    }

    public void deleteInvestor(Long investorId) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));
        investorRepository.delete(investor);
    }

    public Product updateProduct(Long investorId, Long productId, ProductRequestDTO request) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + productId));

        if (product.getInvestor() == null || !product.getInvestor().getId().equals(investor.getId())) {
            throw new ResourceNotFoundException(
                "Product " + productId + " does not belong to investor " + investorId);
        }

        product.setName(request.getName());
        product.setType(request.getType());
        product.setBalance(request.getBalance());

        return productRepository.save(product);
    }

    public void deleteProduct(Long investorId, Long productId) {
        Investor investor = investorRepository.findById(investorId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Investor not found with ID: " + investorId));

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + productId));

        if (product.getInvestor() == null || !product.getInvestor().getId().equals(investor.getId())) {
            throw new ResourceNotFoundException(
                "Product " + productId + " does not belong to investor " + investorId);
        }

        productRepository.delete(product);
    }
}