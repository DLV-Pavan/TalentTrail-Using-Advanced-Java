package com.talenttrail.ats.repository;

import com.talenttrail.ats.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByCandidateId(Long candidateId);
    List<Application> findByCandidateIdAndJobId(Long candidateId, Long jobId);
    List<Application> findByJobId(Long jobId);
    boolean existsByCandidateIdAndJobId(Long candidateId, Long jobId);
    List<Application> findByStageIgnoreCase(String stage);
}
