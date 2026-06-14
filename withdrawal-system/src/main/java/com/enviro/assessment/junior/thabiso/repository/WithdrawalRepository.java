package com.enviro.assessment.junior.thabiso.repository;

import com.enviro.assessment.junior.thabiso.model.WithdrawalRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WithdrawalRepository extends JpaRepository<WithdrawalRequest, Long> {
    List<WithdrawalRequest> findByInvestorIdOrderByTimestampDesc(Long investorId);
    
    List<WithdrawalRequest> findByInvestorIdAndTimestampBetween(
        Long investorId, LocalDateTime startDate, LocalDateTime endDate);
}