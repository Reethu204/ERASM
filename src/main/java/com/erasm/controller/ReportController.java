package com.erasm.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.response.ReportResponse;
import com.erasm.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/allocations")
    public ResponseEntity<List<ReportResponse>> getAllocationReport() {

        return ResponseEntity.ok(
                reportService.getAllocationReport());
    }
}