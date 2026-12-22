package com.talenttrail.ats.dto;

import com.talenttrail.ats.entity.Scorecard;

public class ScorecardResponse {
    private Long id;
    private Long interviewId;
    private Long applicationId;
    private Long interviewerId;
    private Double technicalScore;
    private Double problemSolvingScore;
    private Double communicationScore;
    private String comments;
    private String recommendation;
    private String submittedOn;

    public static ScorecardResponse fromEntity(Scorecard sc) {
        ScorecardResponse dto = new ScorecardResponse();
        dto.id = sc.getId();
        dto.interviewId = sc.getInterview() != null ? sc.getInterview().getId() : null;
        dto.applicationId = sc.getApplication() != null ? sc.getApplication().getId() : null;
        dto.interviewerId = sc.getInterviewer() != null ? sc.getInterviewer().getId() : null;
        dto.technicalScore = sc.getTechnicalScore();
        dto.problemSolvingScore = sc.getProblemSolvingScore();
        dto.communicationScore = sc.getCommunicationScore();
        dto.comments = sc.getComments();
        dto.recommendation = sc.getRecommendation();
        dto.submittedOn = sc.getSubmittedOn();
        return dto;
    }

    public Long getId() { return id; }
    public Long getInterviewId() { return interviewId; }
    public Long getApplicationId() { return applicationId; }
    public Long getInterviewerId() { return interviewerId; }
    public Double getTechnicalScore() { return technicalScore; }
    public Double getProblemSolvingScore() { return problemSolvingScore; }
    public Double getCommunicationScore() { return communicationScore; }
    public String getComments() { return comments; }
    public String getRecommendation() { return recommendation; }
    public String getSubmittedOn() { return submittedOn; }
}
