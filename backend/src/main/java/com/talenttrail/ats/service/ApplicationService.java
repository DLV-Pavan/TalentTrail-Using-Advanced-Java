package com.talenttrail.ats.service;

import com.talenttrail.ats.dto.ApplicationRequest;
import com.talenttrail.ats.dto.ApplicationResponse;
import com.talenttrail.ats.dto.StageHistoryResponse;
import com.talenttrail.ats.entity.Application;
import com.talenttrail.ats.entity.Job;
import com.talenttrail.ats.entity.StageHistory;
import com.talenttrail.ats.entity.User;
import com.talenttrail.ats.exception.DuplicateResourceException;
import com.talenttrail.ats.exception.ResourceNotFoundException;
import com.talenttrail.ats.repository.ApplicationRepository;
import com.talenttrail.ats.repository.JobRepository;
import com.talenttrail.ats.repository.StageHistoryRepository;
import com.talenttrail.ats.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ApplicationService {

    private static final DateTimeFormatter AUDIT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final StageHistoryRepository stageHistoryRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            JobRepository jobRepository,
            UserRepository userRepository,
            StageHistoryRepository stageHistoryRepository
    ) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
        this.stageHistoryRepository = stageHistoryRepository;
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplications(Long candidateId, Long jobId, String stage) {
        List<Application> list;
        if (candidateId != null && jobId != null) {
            list = applicationRepository.findByCandidateIdAndJobId(candidateId, jobId);
        } else if (candidateId != null) {
            list = applicationRepository.findByCandidateId(candidateId);
        } else if (stage != null && !stage.isBlank()) {
            list = applicationRepository.findByStageIgnoreCase(stage.trim());
        } else {
            list = applicationRepository.findAll();
        }
        return list.stream().map(ApplicationResponse::fromEntity).toList();
    }

    @Transactional(readOnly = true)
    public boolean hasApplied(Long candidateId, Long jobId) {
        if (candidateId == null || jobId == null) {
            return false;
        }
        return applicationRepository.existsByCandidateIdAndJobId(candidateId, jobId);
    }

    @Transactional
    public ApplicationResponse submitApplication(ApplicationRequest request) {
        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + request.getJobId()));

        User candidate = resolveCandidate(request.getCandidateId());
        if (candidate == null || !"candidate".equalsIgnoreCase(candidate.getRole())) {
            throw new IllegalArgumentException("Only users with the candidate role can apply for jobs");
        }
        if (applicationRepository.existsByCandidateIdAndJobId(candidate.getId(), job.getId())) {
            throw new DuplicateResourceException("You have already applied for this job position");
        }

        String today = LocalDate.now().toString();
        Application app = new Application();
        app.setJob(job);
        app.setCandidate(candidate);
        app.setCandidateName(request.getCandidateName().trim());
        app.setCandidateEmail(request.getCandidateEmail().trim());
        app.setCandidatePhone(request.getCandidatePhone());
        app.setJobTitle(request.getJobTitle() != null && !request.getJobTitle().isBlank() ? request.getJobTitle() : job.getTitle());
        app.setDepartment(request.getDepartment() != null && !request.getDepartment().isBlank() ? request.getDepartment() : job.getDepartment());
        app.setResumeLink(request.getResumeLink().trim());
        app.setPortfolioLink(request.getPortfolioLink());
        app.setCoverNote(request.getCoverNote());
        app.setStage("Applied");
        app.setAppliedOn(today);
        app.setUpdatedOn(today);

        Application saved = applicationRepository.save(app);

        StageHistory initialHistory = new StageHistory(
                saved,
                "None",
                "Applied",
                saved.getCandidateName(),
                LocalDateTime.now().format(AUDIT_FORMAT)
        );
        stageHistoryRepository.save(initialHistory);

        return ApplicationResponse.fromEntity(saved);
    }

    @Transactional
    public ApplicationResponse updateStage(Long applicationId, String newStage, String changedBy) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + applicationId));

        String fromStage = app.getStage();
        if (!fromStage.equals(newStage)) {
            app.setStage(newStage);
            app.setUpdatedOn(LocalDate.now().toString());
            applicationRepository.save(app);

            StageHistory audit = new StageHistory(
                    app,
                    fromStage,
                    newStage,
                    (changedBy != null && !changedBy.isBlank()) ? changedBy : "HR Recruiter",
                    LocalDateTime.now().format(AUDIT_FORMAT)
            );
            stageHistoryRepository.save(audit);
        }

        return ApplicationResponse.fromEntity(app);
    }

    @Transactional(readOnly = true)
    public List<StageHistoryResponse> getStageHistory(Long applicationId) {
        List<StageHistory> list = applicationId != null
                ? stageHistoryRepository.findByApplicationIdOrderByIdAsc(applicationId)
                : stageHistoryRepository.findAll();
        return list.stream().map(StageHistoryResponse::fromEntity).toList();
    }

    private User resolveCandidate(String candidateId) {
        if (candidateId == null || candidateId.isBlank() || "guest".equalsIgnoreCase(candidateId.trim())) {
            return null;
        }
        try {
            Long id = Long.parseLong(candidateId.trim());
            return userRepository.findById(id).orElse(null);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
