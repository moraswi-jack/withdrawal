package com.enviro.assessment.junior.thabiso.service;

import com.enviro.assessment.junior.thabiso.model.WithdrawalRequest;
import com.enviro.assessment.junior.thabiso.repository.WithdrawalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ReportService {
    
    @Autowired
    private WithdrawalRepository withdrawalRepository;
    
    public ByteArrayInputStream generateCsvReport(Long investorId, String startDate, String endDate) {
        List<WithdrawalRequest> withdrawals;
        
        if (startDate != null && !startDate.isEmpty() && endDate != null && !endDate.isEmpty()) {
            LocalDateTime start = LocalDateTime.parse(startDate + "T00:00:00");
            LocalDateTime end = LocalDateTime.parse(endDate + "T23:59:59");
            withdrawals = withdrawalRepository.findByInvestorIdAndTimestampBetween(investorId, start, end);
        } else {
            withdrawals = withdrawalRepository.findByInvestorIdOrderByTimestampDesc(investorId);
        }
        
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);
        
        // Write CSV header
        writer.println("Withdrawal ID,Investor ID,Product Name,Amount,Status,Timestamp,Notes");
        
        // Write data rows
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        for (WithdrawalRequest withdrawal : withdrawals) {
            writer.printf("%d,%d,%s,%.2f,%s,%s,%s%n",
                withdrawal.getId(),
                withdrawal.getInvestorId(),
                escapeCsv(withdrawal.getProductName()),
                withdrawal.getAmount(),
                withdrawal.getStatus(),
                withdrawal.getTimestamp().format(formatter),
                escapeCsv(withdrawal.getNotes() != null ? withdrawal.getNotes() : "")
            );
        }
        
        writer.flush();
        return new ByteArrayInputStream(out.toByteArray());
    }
    
    private String escapeCsv(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }
}