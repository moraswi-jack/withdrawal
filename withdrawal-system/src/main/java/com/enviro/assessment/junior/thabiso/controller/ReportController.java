package com.enviro.assessment.junior.thabiso.controller;

import com.enviro.assessment.junior.thabiso.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:5173")
public class ReportController {
    
    @Autowired
    private ReportService reportService;
    
    @GetMapping("/csv")
    public ResponseEntity<InputStreamResource> downloadCsvReport(
            @RequestParam Long investorId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        
        ByteArrayInputStream csvStream = reportService.generateCsvReport(investorId, startDate, endDate);
        
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, 
            "attachment; filename=withdrawal_report_investor_" + investorId + ".csv");
        
        return ResponseEntity.ok()
            .headers(headers)
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(new InputStreamResource(csvStream));
    }
}