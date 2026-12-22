package com.talenttrail.ats.service;

import com.talenttrail.ats.dto.ScorecardRequest;
import com.talenttrail.ats.dto.ScorecardResponse;
import com.talenttrail.ats.entity.Application;
import com.talenttrail.ats.entity.Interview;
import com.talenttrail.ats.entity.Scorecard;
import com.talenttrail.ats.entity.User;
import com.talenttrail.ats.exception.ResourceNotFoundException;
import com.talenttrail.ats.repository.ApplicationRepository;
import com.talenttrail.ats.repository.InterviewRepository;
import com.talenttrail.ats.repository.ScorecardRepository;
import com.talenttrail.ats.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ScorecardService {

    private final ScorecardRepository scorecardRepository;
    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public ScorecardService(
            ScorecardRepository scorecardRepository,
            InterviewRepository interviewRepository,
            ApplicationRepository applicationRepository,
            UserRepository userRepository
    ) {
        this.scorecardRepository = scorecardRepository;
        this.interviewRepository = interviewRepository;
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<ScorecardResponse> getScorecards(Long applicationId, Long interviewerId) {
        List<Scorecard> list;
        if (applicationId != null) {
            list = scorecardRepository.findByApplicationId(applicationId);
        } else if (interviewerId != null) {
            list = scorecardRepository.findByInterviewerId(interviewerId);
        } else {
            list = scorecardRepository.findAll();
        }
        return list.stream().map(ScorecardResponse::fromEntity).toList();
    }

    @Transactional
    public ScorecardResponse submitScorecard(ScorecardRequest request) {
        Interview interview = interviewRepository.findById(request.getInterviewId())
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with id: " + request.getInterviewId()));

        Application application = request.getApplicationId() != null
                ? applicationRepository.findById(request.getApplicationId())
                    .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + request.getApplicationId()))
                : interview.getApplication();

        User interviewer = request.getInterviewerId() != null
                ? userRepository.findById(request.getInterviewerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Interviewer not found with id: " + request.getInterviewerId()))
                : interview.getInterviewer();

        Scorecard scorecard = new Scorecard();
        scorecard.setInterview(interview);
        scorecard.setApplication(application);
        scorecard.setInterviewer(interviewer);
        scorecard.setTechnicalScore(request.getTechnicalScore());
        scorecard.setProblemSolvingScore(request.getProblemSolvingScore());
        scorecard.setCommunicationScore(request.getCommunicationScore());
        scorecard.setComments(request.getComments());
        scorecard.setRecommendation(request.getRecommendation());
        scorecard.setSubmittedOn(LocalDate.now().toString());

        Scorecard saved = scorecardRepository.save(scorecard);

        // Automatically mark the interview as completed in the same transaction
        interview.setStatus("completed");
        interviewRepository.save(interview);

        return ScorecardResponse.fromEntity(saved);
    }

    @Transactional
    public ScorecardResponse updateScorecard(Long id, ScorecardRequest request) {
        Scorecard scorecard = scorecardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scorecard not found with id: " + id));

        scorecard.setTechnicalScore(request.getTechnicalScore());
        scorecard.setProblemSolvingScore(request.getProblemSolvingScore());
        scorecard.setCommunicationScore(request.getCommunicationScore());
        scorecard.setComments(request.getComments());
        scorecard.setRecommendation(request.getRecommendation());
        scorecard.setSubmittedOn(LocalDate.now().toString());

        return ScorecardResponse.fromEntity(scorecardRepository.save(scorecard));
    }
}
