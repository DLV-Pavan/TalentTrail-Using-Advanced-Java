package com.talenttrail.ats.repository;

import com.talenttrail.ats.entity.Scorecard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScorecardRepository extends JpaRepository<Scorecard, Long> {
    List<Scorecard> findByApplicationId(Long applicationId);
    List<Scorecard> findByInterviewerId(Long interviewerId);
    List<Scorecard> findByInterviewId(Long interviewId);
}
