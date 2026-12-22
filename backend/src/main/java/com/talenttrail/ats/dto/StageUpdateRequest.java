package com.talenttrail.ats.dto;

import jakarta.validation.constraints.NotBlank;

public class StageUpdateRequest {
    @NotBlank(message = "Stage is required")
    private String stage;

    private String changedBy;

    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }

    public String getChangedBy() { return changedBy; }
    public void setChangedBy(String changedBy) { this.changedBy = changedBy; }
}
