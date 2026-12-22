package com.talenttrail.ats.controller;

import com.talenttrail.ats.dto.InterviewRequest;
import com.talenttrail.ats.dto.InterviewResponse;
import com.talenttrail.ats.service.InterviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping
    public ResponseEntity<List<InterviewResponse>> getInterviews(
            @RequestParam(required = false) Long interviewerId,
            @RequestParam(required = false) Long applicationId
    ) {
        return ResponseEntity.ok(interviewService.getInterviews(interviewerId, applicationId));
    }

    @PostMapping
    public ResponseEntity<InterviewResponse> scheduleInterview(@Valid @RequestBody InterviewRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(interviewService.scheduleInterview(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<InterviewResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> payload
    ) {
        String status = payload.getOrDefault("status", "scheduled");
        return ResponseEntity.ok(interviewService.updateStatus(id, status));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<InterviewResponse> updateInterview(
            @PathVariable Long id,
            @RequestBody InterviewRequest request
    ) {
        return ResponseEntity.ok(interviewService.updateInterview(id, request));
    }
}
