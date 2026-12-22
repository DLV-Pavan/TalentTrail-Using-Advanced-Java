package com.talenttrail.ats.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stage_history")
public class StageHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    @Column(name = "from_stage", nullable = false, length = 40)
    private String fromStage;

    @Column(name = "to_stage", nullable = false, length = 40)
    private String toStage;

    @Column(name = "changed_by", nullable = false, length = 120)
    private String changedBy;

    @Column(name = "changed_on", nullable = false, length = 50)
    private String changedOn;

    public StageHistory() {}

    public StageHistory(Application application, String fromStage, String toStage, String changedBy, String changedOn) {
        this.application = application;
        this.fromStage = fromStage;
        this.toStage = toStage;
        this.changedBy = changedBy;
        this.changedOn = changedOn;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Application getApplication() { return application; }
    public void setApplication(Application application) { this.application = application; }

    public String getFromStage() { return fromStage; }
    public void setFromStage(String fromStage) { this.fromStage = fromStage; }

    public String getToStage() { return toStage; }
    public void setToStage(String toStage) { this.toStage = toStage; }

    public String getChangedBy() { return changedBy; }
    public void setChangedBy(String changedBy) { this.changedBy = changedBy; }

    public String getChangedOn() { return changedOn; }
    public void setChangedOn(String changedOn) { this.changedOn = changedOn; }
}
