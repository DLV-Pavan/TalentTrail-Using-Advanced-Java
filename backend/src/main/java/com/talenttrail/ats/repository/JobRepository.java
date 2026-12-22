package com.talenttrail.ats.repository;

import com.talenttrail.ats.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByStatusIgnoreCase(String status);
    List<Job> findByDepartmentIgnoreCase(String department);
}
