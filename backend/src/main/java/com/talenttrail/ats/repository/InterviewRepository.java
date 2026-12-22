package com.talenttrail.ats.repository;

import com.talenttrail.ats.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewRepository extends JpaRepository<Interview, Long> {
    List<Interview> findByInterviewerId(Long interviewerId);
    List<Interview> findByApplicationId(Long applicationId);
    List<Interview> findByStatusIgnoreCase(String status);
}
