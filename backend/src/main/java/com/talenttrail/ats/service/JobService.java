package com.talenttrail.ats.service;

import com.talenttrail.ats.entity.Job;
import com.talenttrail.ats.exception.ResourceNotFoundException;
import com.talenttrail.ats.repository.JobRepository;
import com.talenttrail.ats.repository.ApplicationRepository;
import com.talenttrail.ats.repository.InterviewRepository;
import com.talenttrail.ats.repository.ScorecardRepository;
import com.talenttrail.ats.entity.Application;
import com.talenttrail.ats.entity.Interview;
import com.talenttrail.ats.entity.Scorecard;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final InterviewRepository interviewRepository;
    private final ScorecardRepository scorecardRepository;

    public JobService(
            JobRepository jobRepository,
            ApplicationRepository applicationRepository,
            InterviewRepository interviewRepository,
            ScorecardRepository scorecardRepository
    ) {
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.interviewRepository = interviewRepository;
        this.scorecardRepository = scorecardRepository;
    }

    public List<Job> getAllJobs(String status, String department) {
        if (status != null && !status.isBlank()) {
            return jobRepository.findByStatusIgnoreCase(status.trim());
        }
        if (department != null && !department.isBlank()) {
            return jobRepository.findByDepartmentIgnoreCase(department.trim());
        }
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    @Transactional
    public Job createJob(Job job) {
        job.setId(null);
        if (job.getStatus() == null || job.getStatus().isBlank()) {
            job.setStatus("open");
        }
        if (job.getPostedOn() == null || job.getPostedOn().isBlank()) {
            job.setPostedOn(LocalDate.now().toString());
        }
        return jobRepository.save(job);
    }

    @Transactional
    public Job updateJob(Long id, Job updated) {
        Job existing = getJobById(id);
        existing.setTitle(updated.getTitle());
        existing.setDepartment(updated.getDepartment());
        existing.setLocation(updated.getLocation());
        existing.setType(updated.getType());
        existing.setExperience(updated.getExperience());
        existing.setSalary(updated.getSalary());
        existing.setDescription(updated.getDescription());
        existing.setSkills(updated.getSkills());
        if (updated.getStatus() != null && !updated.getStatus().isBlank()) {
            existing.setStatus(updated.getStatus());
        }
        return jobRepository.save(existing);
    }

    @Transactional
    public Job toggleJobStatus(Long id, String status) {
        Job existing = getJobById(id);
        if (status != null && !status.isBlank()) {
            existing.setStatus(status.trim().toLowerCase());
        } else {
            existing.setStatus("open".equalsIgnoreCase(existing.getStatus()) ? "closed" : "open");
        }
        return jobRepository.save(existing);
    }

    @Transactional
    public void deleteJob(Long id) {
        Job existing = getJobById(id);

        for (Application application : applicationRepository.findByJobId(id)) {
            for (Scorecard scorecard : scorecardRepository.findByApplicationId(application.getId())) {
                scorecardRepository.delete(scorecard);
            }
            for (Interview interview : interviewRepository.findByApplicationId(application.getId())) {
                interviewRepository.delete(interview);
            }
            applicationRepository.delete(application);
        }

        jobRepository.delete(existing);
    }
}
