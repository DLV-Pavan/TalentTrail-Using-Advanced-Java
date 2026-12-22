package com.talenttrail.ats.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Dedicated JDBC Repository using Spring JdbcTemplate with native SQL JOIN and GROUP BY queries.
 * Complements Hibernate/JPA repositories for executive recruitment analytics.
 */
@Repository
public class AnalyticsJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public AnalyticsJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Long> getStageCounts() {
        String sql = "SELECT stage, COUNT(*) AS total FROM applications GROUP BY stage";
        Map<String, Long> counts = new LinkedHashMap<>();
        jdbcTemplate.query(sql, rs -> {
            counts.put(rs.getString("stage"), rs.getLong("total"));
        });
        return counts;
    }

    public List<Map<String, Object>> getDepartmentApplicationCounts() {
        String sql = """
                SELECT j.department AS department,
                       COUNT(a.id) AS totalApplications
                FROM jobs j
                LEFT JOIN applications a ON a.job_id = j.id
                GROUP BY j.department
                ORDER BY totalApplications DESC
                """;
        return jdbcTemplate.queryForList(sql);
    }

    public Map<String, Object> getScorecardBenchmarks() {
        String sql = """
                SELECT COUNT(*) AS totalScorecards,
                       ROUND(COALESCE(AVG(technical_score), 0), 2) AS avgTechnical,
                       ROUND(COALESCE(AVG(problem_solving_score), 0), 2) AS avgProblemSolving,
                       ROUND(COALESCE(AVG(communication_score), 0), 2) AS avgCommunication
                FROM scorecards
                """;
        return jdbcTemplate.queryForMap(sql);
    }
}
