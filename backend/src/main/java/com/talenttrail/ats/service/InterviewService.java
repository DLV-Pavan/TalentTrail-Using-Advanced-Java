package com.talenttrail.ats.service;

import com.talenttrail.ats.dto.InterviewRequest;
import com.talenttrail.ats.dto.InterviewResponse;
import com.talenttrail.ats.entity.Application;
import com.talenttrail.ats.entity.Interview;
import com.talenttrail.ats.entity.User;
import com.talenttrail.ats.exception.ResourceNotFoundException;
import com.talenttrail.ats.repository.ApplicationRepository;
import com.talenttrail.ats.repository.InterviewRepository;
import com.talenttrail.ats.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public InterviewService(
            InterviewRepository interviewRepository,
            ApplicationRepository applicationRepository,
            UserRepository userRepository
    ) {
        this.interviewRepository = interviewRepository;
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<InterviewResponse> getInterviews(Long interviewerId, Long applicationId) {
        List<Interview> list;
        if (interviewerId != null) {
            list = interviewRepository.findByInterviewerId(interviewerId);
        } else if (applicationId != null) {
            list = interviewRepository.findByApplicationId(applicationId);
        } else {
            list = interviewRepository.findAll();
        }
        return list.stream().map(InterviewResponse::fromEntity).toList();
    }

    @Transactional
    public InterviewResponse scheduleInterview(InterviewRequest request) {
        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + request.getApplicationId()));

        User interviewer = userRepository.findById(request.getInterviewerId())
                .orElseThrow(() -> new ResourceNotFoundException("Interviewer not found with id: " + request.getInterviewerId()));

        Interview interview = new Interview();
        interview.setApplication(application);
        interview.setInterviewer(interviewer);
        interview.setInterviewerName(
                request.getInterviewerName() != null && !request.getInterviewerName().isBlank()
                        ? request.getInterviewerName()
                        : interviewer.getName()
        );
        interview.setCandidateName(
                request.getCandidateName() != null && !request.getCandidateName().isBlank()
                        ? request.getCandidateName()
                        : application.getCandidateName()
        );
        interview.setJobTitle(
                request.getJobTitle() != null && !request.getJobTitle().isBlank()
                        ? request.getJobTitle()
                        : application.getJobTitle()
        );
        interview.setDate(request.getDate());
        interview.setTime(request.getTime());
        interview.setMode(request.getMode() != null && !request.getMode().isBlank() ? request.getMode() : "Google Meet");
        interview.setMeetingLink(request.getMeetingLink());
        interview.setStatus(request.getStatus() != null && !request.getStatus().isBlank() ? request.getStatus() : "scheduled");

        Interview saved = interviewRepository.save(interview);
        return InterviewResponse.fromEntity(saved);
    }

    @Transactional
    public InterviewResponse updateStatus(Long id, String status) {
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with id: " + id));
        interview.setStatus(status);
        return InterviewResponse.fromEntity(interviewRepository.save(interview));
    }

    @Transactional
    public InterviewResponse updateInterview(Long id, InterviewRequest request) {
        Interview interview = interviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with id: " + id));

        if (request.getDate() != null) interview.setDate(request.getDate());
        if (request.getTime() != null) interview.setTime(request.getTime());
        if (request.getMode() != null) interview.setMode(request.getMode());
        if (request.getMeetingLink() != null) interview.setMeetingLink(request.getMeetingLink());
        if (request.getStatus() != null) interview.setStatus(request.getStatus());

        return InterviewResponse.fromEntity(interviewRepository.save(interview));
    }
}
