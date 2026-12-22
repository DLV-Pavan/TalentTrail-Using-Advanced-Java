package com.talenttrail.ats.dto;

import com.talenttrail.ats.entity.Application;

public class ApplicationResponse {
    private Long id;
    private Long jobId;
    private Long candidateId;
    private String candidateName;
    private String candidateEmail;
    private String candidatePhone;
    private String jobTitle;
    private String department;
    private String resumeLink;
    private String portfolioLink;
    private String coverNote;
    private String stage;
    private String appliedOn;
    private String updatedOn;

    public static ApplicationResponse fromEntity(Application app) {
        ApplicationResponse dto = new ApplicationResponse();
        dto.id = app.getId();
        dto.jobId = app.getJob() != null ? app.getJob().getId() : null;
        dto.candidateId = app.getCandidate() != null ? app.getCandidate().getId() : null;
        dto.candidateName = app.getCandidateName();
        dto.candidateEmail = app.getCandidateEmail();
        dto.candidatePhone = app.getCandidatePhone();
        dto.jobTitle = app.getJobTitle();
        dto.department = app.getDepartment();
        dto.resumeLink = app.getResumeLink();
        dto.portfolioLink = app.getPortfolioLink();
        dto.coverNote = app.getCoverNote();
        dto.stage = app.getStage();
        dto.appliedOn = app.getAppliedOn();
        dto.updatedOn = app.getUpdatedOn();
        return dto;
    }

    public Long getId() { return id; }
    public Long getJobId() { return jobId; }
    public Long getCandidateId() { return candidateId; }
    public String getCandidateName() { return candidateName; }
    public String getCandidateEmail() { return candidateEmail; }
    public String getCandidatePhone() { return candidatePhone; }
    public String getJobTitle() { return jobTitle; }
    public String getDepartment() { return department; }
    public String getResumeLink() { return resumeLink; }
    public String getPortfolioLink() { return portfolioLink; }
    public String getCoverNote() { return coverNote; }
    public String getStage() { return stage; }
    public String getAppliedOn() { return appliedOn; }
    public String getUpdatedOn() { return updatedOn; }
}
