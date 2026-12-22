package com.talenttrail.ats.controller;

import com.talenttrail.ats.dto.ScorecardRequest;
import com.talenttrail.ats.dto.ScorecardResponse;
import com.talenttrail.ats.service.ScorecardService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scorecards")
public class ScorecardController {

    private final ScorecardService scorecardService;

    public ScorecardController(ScorecardService scorecardService) {
        this.scorecardService = scorecardService;
    }

    @GetMapping
    public ResponseEntity<List<ScorecardResponse>> getScorecards(
            @RequestParam(required = false) Long applicationId,
            @RequestParam(required = false) Long interviewerId
    ) {
        return ResponseEntity.ok(scorecardService.getScorecards(applicationId, interviewerId));
    }

    @PostMapping
    public ResponseEntity<ScorecardResponse> submitScorecard(@Valid @RequestBody ScorecardRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(scorecardService.submitScorecard(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ScorecardResponse> updateScorecard(
            @PathVariable Long id,
            @Valid @RequestBody ScorecardRequest request
    ) {
        return ResponseEntity.ok(scorecardService.updateScorecard(id, request));
    }
}
