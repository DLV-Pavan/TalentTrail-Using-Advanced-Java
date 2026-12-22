package com.talenttrail.ats.repository;

import com.talenttrail.ats.entity.StageHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StageHistoryRepository extends JpaRepository<StageHistory, Long> {
    List<StageHistory> findByApplicationIdOrderByIdAsc(Long applicationId);
}
