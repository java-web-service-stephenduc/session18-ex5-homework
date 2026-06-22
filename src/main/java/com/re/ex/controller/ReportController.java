package com.re.ex.controller;

import com.re.ex.dto.RevenueResponse;
import com.re.ex.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RevenueResponse> getRevenue(
            @RequestParam(defaultValue = "day") String type,
            @RequestParam(required = false) String period) {
        return ResponseEntity.ok(reportService.getRevenue(type, period));
    }
}
