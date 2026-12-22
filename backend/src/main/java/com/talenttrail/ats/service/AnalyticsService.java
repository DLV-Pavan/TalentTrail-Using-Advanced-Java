package com.talenttrail.ats.service;

import com.talenttrail.ats.repository.AnalyticsJdbcRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class AnalyticsService {

    private final AnalyticsJdbcRepository analyticsJdbcRepository;

    public AnalyticsService(AnalyticsJdbcRepository analyticsJdbcRepository) {
        this.analyticsJdbcRepository = analyticsJdbcRepository;
    }

    public Map<String, Object> getExecutiveSummary() {
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("pipelineStageCounts", analyticsJdbcRepository.getStageCounts());
        summary.put("departmentDemand", analyticsJdbcRepository.getDepartmentApplicationCounts());
        summary.put("scorecardBenchmarks", analyticsJdbcRepository.getScorecardBenchmarks());
        return summary;
    }
}
