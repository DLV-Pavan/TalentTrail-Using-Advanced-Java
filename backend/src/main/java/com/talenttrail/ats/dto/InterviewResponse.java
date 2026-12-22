package com.talenttrail.ats.dto;

import com.talenttrail.ats.entity.Interview;

public class InterviewResponse {
    private Long id;
    private Long applicationId;
    private Long interviewerId;
    private String interviewerName;
    private String candidateName;
    private String jobTitle;
    private String date;
    private String time;
    private String mode;
    private String meetingLink;
    private String status;

    public static InterviewResponse fromEntity(Interview inv) {
        InterviewResponse dto = new InterviewResponse();
        dto.id = inv.getId();
        dto.applicationId = inv.getApplication() != null ? inv.getApplication().getId() : null;
        dto.interviewerId = inv.getInterviewer() != null ? inv.getInterviewer().getId() : null;
        dto.interviewerName = inv.getInterviewerName();
        dto.candidateName = inv.getCandidateName();
        dto.jobTitle = inv.getJobTitle();
        dto.date = inv.getDate();
        dto.time = inv.getTime();
        dto.mode = inv.getMode();
        dto.meetingLink = inv.getMeetingLink();
        dto.status = inv.getStatus();
        return dto;
    }

    public Long getId() { return id; }
    public Long getApplicationId() { return applicationId; }
    public Long getInterviewerId() { return interviewerId; }
    public String getInterviewerName() { return interviewerName; }
    public String getCandidateName() { return candidateName; }
    public String getJobTitle() { return jobTitle; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getMode() { return mode; }
    public String getMeetingLink() { return meetingLink; }
    public String getStatus() { return status; }
}
