package com.talenttrail.ats.controller;

import com.talenttrail.ats.dto.ApplicationRequest;
import com.talenttrail.ats.dto.ApplicationResponse;
import com.talenttrail.ats.dto.StageHistoryResponse;
import com.talenttrail.ats.dto.StageUpdateRequest;
import com.talenttrail.ats.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("/applications")
    public ResponseEntity<List<ApplicationResponse>> getApplications(
            @RequestParam(required = false) Long candidateId,
            @RequestParam(required = false) Long jobId,
            @RequestParam(required = false) String stage
    ) {
        return ResponseEntity.ok(applicationService.getApplications(candidateId, jobId, stage));
    }

    @GetMapping("/applications/exists")
    public ResponseEntity<Map<String, Boolean>> hasApplied(
            @RequestParam Long candidateId,
            @RequestParam Long jobId
    ) {
        return ResponseEntity.ok(Map.of("applied", applicationService.hasApplied(candidateId, jobId)));
    }

    @PostMapping("/applications")
    public ResponseEntity<ApplicationResponse> submitApplication(@Valid @RequestBody ApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.submitApplication(request));
    }

    @PatchMapping("/applications/{id}/stage")
    public ResponseEntity<ApplicationResponse> updateStage(
            @PathVariable Long id,
            @Valid @RequestBody StageUpdateRequest request
    ) {
        return ResponseEntity.ok(applicationService.updateStage(id, request.getStage(), request.getChangedBy()));
    }

    @GetMapping("/applications/{id}/history")
    public ResponseEntity<List<StageHistoryResponse>> getApplicationHistory(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.getStageHistory(id));
    }

    @GetMapping("/stage-history")
    public ResponseEntity<List<StageHistoryResponse>> getAllStageHistory(
            @RequestParam(required = false) Long applicationId
    ) {
        return ResponseEntity.ok(applicationService.getStageHistory(applicationId));
    }
}
