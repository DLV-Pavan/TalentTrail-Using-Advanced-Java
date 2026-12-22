package com.talenttrail.ats.dto;

import com.talenttrail.ats.entity.StageHistory;

public class StageHistoryResponse {
    private Long id;
    private Long applicationId;
    private String fromStage;
    private String toStage;
    private String changedBy;
    private String changedOn;

    public static StageHistoryResponse fromEntity(StageHistory history) {
        StageHistoryResponse dto = new StageHistoryResponse();
        dto.id = history.getId();
        dto.applicationId = history.getApplication() != null ? history.getApplication().getId() : null;
        dto.fromStage = history.getFromStage();
        dto.toStage = history.getToStage();
        dto.changedBy = history.getChangedBy();
        dto.changedOn = history.getChangedOn();
        return dto;
    }

    public Long getId() { return id; }
    public Long getApplicationId() { return applicationId; }
    public String getFromStage() { return fromStage; }
    public String getToStage() { return toStage; }
    public String getChangedBy() { return changedBy; }
    public String getChangedOn() { return changedOn; }
}
